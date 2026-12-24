// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_migrateChat;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hh7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ hh7(pk7 pk7Var, Context context, de deVar, ym7 ym7Var, long j, jc2 jc2Var, e eVar, TLMethod_messages_migrateChat tLMethod_messages_migrateChat) {
        this.d = pk7Var;
        this.c = context;
        this.e = deVar;
        this.f = ym7Var;
        this.b = j;
        this.g = jc2Var;
        this.h = eVar;
        this.i = tLMethod_messages_migrateChat;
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
                pk7 pk7Var = (pk7) obj6;
                de deVar = (de) obj5;
                ym7 ym7Var = (ym7) obj4;
                jc2 jc2Var = (jc2) obj3;
                e eVar = (e) obj2;
                TLMethod_messages_migrateChat tLMethod_messages_migrateChat = (TLMethod_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error != null) {
                    if (jc2Var != null) {
                        jc2Var.run();
                    }
                    bm.g3(new li7((Object) pk7Var, (Object) ym7Var, (Object) context, (Object) deVar, (Object) tL_error, (Object) eVar, (Object) tLMethod_messages_migrateChat, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        bm.g3(new qe(deVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pk7Var.b4(updates, false);
                    bm.g3(new kx6((Object) ym7Var, (Object) updates, this.b, (byte) 4));
                    break;
                }
            default:
                final a9b a9bVar = (a9b) obj6;
                final vpc vpcVar = (vpc) obj5;
                final String str = (String) obj4;
                final k0c k0cVar = (k0c) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                bm.g3(new Runnable() { // from class: r7b
                    @Override // java.lang.Runnable
                    public final void run() {
                        d96 d96Var;
                        a9b a9bVar2 = a9b.this;
                        TLObject tLObject2 = tLObject;
                        vpc vpcVar2 = vpcVar;
                        long j2 = j;
                        String str3 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        k0c k0cVar2 = k0cVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str4 = str2;
                        e R = LaunchActivity.R();
                        j41 b0 = !bm.w1(R) ? j41.b0(R) : j41.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 == null || !"BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                vpcVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!pk7.u1(a9bVar2.a).l5()) {
                                vpcVar2.a(0L, Boolean.FALSE);
                                a9b.d0(context3, k0cVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                uab uabVar = new uab(context3, k0cVar2, j2, 1, chatInvite2.title, new y7b(a9bVar2, zArr, str4, chatInvite2, vpcVar2, (byte) 0), 0L);
                                uabVar.setOnDismissListener(new z7b((byte) 0, vpcVar2, zArr));
                                uabVar.show();
                                return;
                            }
                        }
                        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                        Utilities.d.b(new x7b(a9bVar2, tL_payments_paymentResult, b2));
                        TLRPC.Updates updates2 = tL_payments_paymentResult.updates;
                        TLRPC.Update update = updates2.update;
                        long j3 = update instanceof TL_update.TL_updateChannel ? -((TL_update.TL_updateChannel) update).channel_id : 0L;
                        if (updates2.updates != null) {
                            for (int i = 0; i < tL_payments_paymentResult.updates.updates.size(); i++) {
                                if (tL_payments_paymentResult.updates.updates.get(i) instanceof TL_update.TL_updateChannel) {
                                    j3 = -((TL_update.TL_updateChannel) tL_payments_paymentResult.updates.updates.get(i)).channel_id;
                                }
                            }
                        }
                        vpcVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, wi6.M0(2131744475, null), bm.W2(wi6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.L1;
                        if (launchActivity != null && (d96Var = launchActivity.w0) != null) {
                            d96Var.c(true);
                        }
                        a9bVar2.Q(true);
                        a9bVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ hh7(a9b a9bVar, vpc vpcVar, long j, String str, Context context, k0c k0cVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = a9bVar;
        this.e = vpcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = k0cVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
