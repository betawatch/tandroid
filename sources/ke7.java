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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ ke7(qh7 qh7Var, Context context, wd wdVar, ak7 ak7Var, long j, cc2 cc2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = qh7Var;
        this.c = context;
        this.e = wdVar;
        this.f = ak7Var;
        this.b = j;
        this.g = cc2Var;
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
                qh7 qh7Var = (qh7) obj6;
                wd wdVar = (wd) obj5;
                ak7 ak7Var = (ak7) obj4;
                cc2 cc2Var = (cc2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error != null) {
                    if (cc2Var != null) {
                        cc2Var.run();
                    }
                    ul.e3(new lf7((Object) qh7Var, (Object) ak7Var, (Object) context, (Object) wdVar, (Object) tL_error, (Object) eVar, (Object) tL_messages_migrateChat, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        ul.e3(new je(wdVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    qh7Var.Z3(updates, false);
                    ul.e3(new qu6((Object) ak7Var, (Object) updates, this.b, (byte) 5));
                    break;
                }
            default:
                final x4b x4bVar = (x4b) obj6;
                final fkc fkcVar = (fkc) obj5;
                final String str = (String) obj4;
                final nvb nvbVar = (nvb) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                ul.e3(new Runnable() { // from class: o3b
                    @Override // java.lang.Runnable
                    public final void run() {
                        k66 k66Var;
                        x4b x4bVar2 = x4b.this;
                        TLObject tLObject2 = tLObject;
                        fkc fkcVar2 = fkcVar;
                        long j2 = j;
                        String str3 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        nvb nvbVar2 = nvbVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str4 = str2;
                        e Q = LaunchActivity.Q();
                        h41 b0 = !ul.u1(Q) ? h41.b0(Q) : h41.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 == null || !"BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                fkcVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, fg6.a0(null, null, 2131743475, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!qh7.s1(x4bVar2.a).j5()) {
                                fkcVar2.a(0L, Boolean.FALSE);
                                x4b.d0(context3, nvbVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                q6b q6bVar = new q6b(context3, nvbVar2, j2, 1, chatInvite2.title, new rv7(x4bVar2, zArr, str4, chatInvite2, fkcVar2, (byte) 28), 0L);
                                q6bVar.setOnDismissListener(new v3b((byte) 0, fkcVar2, zArr));
                                q6bVar.show();
                                return;
                            }
                        }
                        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                        Utilities.d.b(new u3b(x4bVar2, tL_payments_paymentResult, b2));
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
                        fkcVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, fg6.M0(2131744593, null), ul.U2(fg6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null && (k66Var = launchActivity.w0) != null) {
                            k66Var.c(true);
                        }
                        x4bVar2.Q(true);
                        x4bVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ ke7(x4b x4bVar, fkc fkcVar, long j, String str, Context context, nvb nvbVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = x4bVar;
        this.e = fkcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = nvbVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
