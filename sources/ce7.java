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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ ce7(kh7 kh7Var, Context context, qd qdVar, uj7 uj7Var, long j, xb2 xb2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = kh7Var;
        this.c = context;
        this.e = qdVar;
        this.f = uj7Var;
        this.b = j;
        this.g = xb2Var;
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
                kh7 kh7Var = (kh7) obj6;
                qd qdVar = (qd) obj5;
                uj7 uj7Var = (uj7) obj4;
                xb2 xb2Var = (xb2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error != null) {
                    if (xb2Var != null) {
                        xb2Var.run();
                    }
                    pl.e3(new gf7((Object) kh7Var, (Object) uj7Var, (Object) context, (Object) qdVar, (Object) tL_error, (Object) eVar, (Object) tL_messages_migrateChat, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        pl.e3(new de(qdVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kh7Var.Z3(updates, false);
                    pl.e3(new ku6((Object) uj7Var, (Object) updates, this.b, (byte) 6));
                    break;
                }
            default:
                final o4b o4bVar = (o4b) obj6;
                final yjc yjcVar = (yjc) obj5;
                final String str = (String) obj4;
                final hvb hvbVar = (hvb) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                pl.e3(new Runnable() { // from class: f3b
                    @Override // java.lang.Runnable
                    public final void run() {
                        f66 f66Var;
                        o4b o4bVar2 = o4b.this;
                        TLObject tLObject2 = tLObject;
                        yjc yjcVar2 = yjcVar;
                        long j2 = j;
                        String str3 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        hvb hvbVar2 = hvbVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str4 = str2;
                        e Q = LaunchActivity.Q();
                        c41 b0 = !pl.u1(Q) ? c41.b0(Q) : c41.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 == null || !"BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                yjcVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, ag6.a0(null, null, 2131743474, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!kh7.s1(o4bVar2.a).j5()) {
                                yjcVar2.a(0L, Boolean.FALSE);
                                o4b.d0(context3, hvbVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                h6b h6bVar = new h6b(context3, hvbVar2, j2, 1, chatInvite2.title, new kv7(o4bVar2, zArr, str4, chatInvite2, yjcVar2, (byte) 28), 0L);
                                h6bVar.setOnDismissListener(new m3b((byte) 0, yjcVar2, zArr));
                                h6bVar.show();
                                return;
                            }
                        }
                        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                        Utilities.d.b(new l3b(o4bVar2, tL_payments_paymentResult, b2));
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
                        yjcVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, ag6.M0(2131744592, null), pl.U2(ag6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null && (f66Var = launchActivity.w0) != null) {
                            f66Var.c(true);
                        }
                        o4bVar2.Q(true);
                        o4bVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ ce7(o4b o4bVar, yjc yjcVar, long j, String str, Context context, hvb hvbVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = o4bVar;
        this.e = yjcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = hvbVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
