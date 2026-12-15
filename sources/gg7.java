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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class gg7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ gg7(oj7 oj7Var, Context context, de deVar, wl7 wl7Var, long j, kc2 kc2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = oj7Var;
        this.c = context;
        this.e = deVar;
        this.f = wl7Var;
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
                oj7 oj7Var = (oj7) obj6;
                de deVar = (de) obj5;
                wl7 wl7Var = (wl7) obj4;
                kc2 kc2Var = (kc2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error != null) {
                    if (kc2Var != null) {
                        kc2Var.run();
                    }
                    bm.f3(new hh7((Object) oj7Var, (Object) wl7Var, (Object) context, (Object) deVar, (Object) tL_error, (Object) eVar, (Object) tL_messages_migrateChat, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        bm.f3(new qe(deVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    oj7Var.Z3(updates, false);
                    bm.f3(new kw6((Object) wl7Var, (Object) updates, this.b, (byte) 5));
                    break;
                }
            default:
                final g7b g7bVar = (g7b) obj6;
                final vmc vmcVar = (vmc) obj5;
                final String str = (String) obj4;
                final cyb cybVar = (cyb) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                bm.f3(new Runnable() { // from class: x5b
                    @Override // java.lang.Runnable
                    public final void run() {
                        q86 q86Var;
                        g7b g7bVar2 = g7b.this;
                        TLObject tLObject2 = tLObject;
                        vmc vmcVar2 = vmcVar;
                        long j2 = j;
                        String str3 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        cyb cybVar2 = cybVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str4 = str2;
                        e Q = LaunchActivity.Q();
                        m41 b0 = !bm.v1(Q) ? m41.b0(Q) : m41.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 == null || !"BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                vmcVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, ki6.a0(null, null, 2131743436, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!oj7.s1(g7bVar2.a).j5()) {
                                vmcVar2.a(0L, Boolean.FALSE);
                                g7b.d0(context3, cybVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                b9b b9bVar = new b9b(context3, cybVar2, j2, 1, chatInvite2.title, new e98((Object) g7bVar2, (Object) zArr, (Object) str4, (Object) chatInvite2, (Object) vmcVar2, (byte) 28), 0L);
                                b9bVar.setOnDismissListener(new e6b((byte) 0, vmcVar2, zArr));
                                b9bVar.show();
                                return;
                            }
                        }
                        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                        Utilities.d.b(new d6b(g7bVar2, tL_payments_paymentResult, b2));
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
                        vmcVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, ki6.M0(2131744554, null), bm.V2(ki6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.I1;
                        if (launchActivity != null && (q86Var = launchActivity.w0) != null) {
                            q86Var.c(true);
                        }
                        g7bVar2.Q(true);
                        g7bVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ gg7(g7b g7bVar, vmc vmcVar, long j, String str, Context context, cyb cybVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = g7bVar;
        this.e = vmcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = cybVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
