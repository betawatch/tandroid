// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jm7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ jm7(wp7 wp7Var, Context context, df dfVar, gs7 gs7Var, long j, be2 be2Var, e eVar, s7d s7dVar) {
        this.d = wp7Var;
        this.c = context;
        this.e = dfVar;
        this.f = gs7Var;
        this.b = j;
        this.g = be2Var;
        this.h = eVar;
        this.i = s7dVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                wp7 wp7Var = (wp7) obj6;
                df dfVar = (df) obj5;
                gs7 gs7Var = (gs7) obj4;
                be2 be2Var = (be2) obj3;
                e eVar = (e) obj2;
                s7d s7dVar = (s7d) obj;
                Context context = this.c;
                if (tL_error != null) {
                    if (be2Var != null) {
                        be2Var.run();
                    }
                    an.h3(new mn7((Object) wp7Var, (Object) gs7Var, (Object) context, (Object) dfVar, (Object) tL_error, (Object) eVar, (Object) s7dVar, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        an.h3(new rf(dfVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    wp7Var.f4(updates, false);
                    an.h3(new xo6((Object) gs7Var, (Object) updates, this.b, (byte) 7));
                    break;
                }
            default:
                final tfb tfbVar = (tfb) obj6;
                final xfe xfeVar = (xfe) obj5;
                final String str = (String) obj4;
                final bqd bqdVar = (bqd) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                an.h3(new Runnable() { // from class: jeb
                    @Override // java.lang.Runnable
                    public final void run() {
                        te6 te6Var;
                        tfb tfbVar2 = tfb.this;
                        TLObject tLObject2 = tLObject;
                        xfe xfeVar2 = xfeVar;
                        long j2 = j;
                        String str3 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        bqd bqdVar2 = bqdVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str4 = str2;
                        e R = LaunchActivity.R();
                        w51 b0 = !an.w1(R) ? w51.b0(R) : w51.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof zmc)) {
                            if (tL_error2 == null || !"BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                xfeVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!wp7.w1(tfbVar2.a).p5()) {
                                xfeVar2.a(0L, Boolean.FALSE);
                                tfb.d0(context3, bqdVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                mhb mhbVar = new mhb(context3, bqdVar2, j2, 1, chatInvite2.title, new qeb(tfbVar2, zArr, str4, chatInvite2, xfeVar2, (byte) 0), 0L);
                                mhbVar.setOnDismissListener(new reb((byte) 0, xfeVar2, zArr));
                                mhbVar.show();
                                return;
                            }
                        }
                        zmc zmcVar = (zmc) tLObject2;
                        Utilities.d.b(new peb(tfbVar2, zmcVar, b2));
                        TLRPC.Updates updates2 = zmcVar.updates;
                        p8c p8cVar = updates2.update;
                        long j3 = p8cVar instanceof b9c ? -((b9c) p8cVar).channel_id : 0L;
                        if (updates2.updates != null) {
                            for (int i = 0; i < zmcVar.updates.updates.size(); i++) {
                                if (zmcVar.updates.updates.get(i) instanceof b9c) {
                                    j3 = -((b9c) zmcVar.updates.updates.get(i)).channel_id;
                                }
                            }
                        }
                        xfeVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, oo6.M0(2131744447, null), an.X2(oo6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null && (te6Var = launchActivity.z0) != null) {
                            te6Var.c(true);
                        }
                        tfbVar2.Q(true);
                        tfbVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ jm7(tfb tfbVar, xfe xfeVar, long j, String str, Context context, bqd bqdVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = tfbVar;
        this.e = xfeVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = bqdVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
