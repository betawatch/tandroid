// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class dg7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ dg7(lj7 lj7Var, Context context, de deVar, tl7 tl7Var, long j, kc2 kc2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = lj7Var;
        this.c = context;
        this.e = deVar;
        this.f = tl7Var;
        this.b = j;
        this.g = kc2Var;
        this.h = eVar;
        this.i = tL_messages_migrateChat;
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
                lj7 lj7Var = (lj7) obj6;
                de deVar = (de) obj5;
                tl7 tl7Var = (tl7) obj4;
                kc2 kc2Var = (kc2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error != null) {
                    if (kc2Var != null) {
                        kc2Var.run();
                    }
                    bm.f3(new eh7((Object) lj7Var, (Object) tl7Var, (Object) context, (Object) deVar, (Object) tL_error, (Object) eVar, (Object) tL_messages_migrateChat, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        bm.f3(new qe(deVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    lj7Var.Z3(updates, false);
                    bm.f3(new hw6((Object) tl7Var, (Object) updates, this.b, (byte) 5));
                    break;
                }
            default:
                final d7b d7bVar = (d7b) obj6;
                final qmc qmcVar = (qmc) obj5;
                final String str = (String) obj4;
                final yxb yxbVar = (yxb) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                bm.f3(new Runnable() { // from class: u5b
                    @Override // java.lang.Runnable
                    public final void run() {
                        n86 n86Var;
                        d7b d7bVar2 = d7b.this;
                        TLObject tLObject2 = tLObject;
                        qmc qmcVar2 = qmcVar;
                        long j2 = j;
                        String str3 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        yxb yxbVar2 = yxbVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str4 = str2;
                        e Q = LaunchActivity.Q();
                        m41 b0 = !bm.v1(Q) ? m41.b0(Q) : m41.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 == null || !"BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                qmcVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, hi6.a0(null, null, 2131743436, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!lj7.s1(d7bVar2.a).j5()) {
                                qmcVar2.a(0L, Boolean.FALSE);
                                d7b.d0(context3, yxbVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                y8b y8bVar = new y8b(context3, yxbVar2, j2, 1, chatInvite2.title, new b98((Object) d7bVar2, (Object) zArr, (Object) str4, (Object) chatInvite2, (Object) qmcVar2, (byte) 28), 0L);
                                y8bVar.setOnDismissListener(new b6b((byte) 0, qmcVar2, zArr));
                                y8bVar.show();
                                return;
                            }
                        }
                        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                        Utilities.d.b(new a6b(d7bVar2, tL_payments_paymentResult, b2));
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
                        qmcVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, hi6.M0(2131744554, null), bm.V2(hi6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.I1;
                        if (launchActivity != null && (n86Var = launchActivity.w0) != null) {
                            n86Var.c(true);
                        }
                        d7bVar2.Q(true);
                        d7bVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ dg7(d7b d7bVar, qmc qmcVar, long j, String str, Context context, yxb yxbVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = d7bVar;
        this.e = qmcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = yxbVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
