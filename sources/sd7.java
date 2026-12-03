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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sd7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ sd7(ah7 ah7Var, Context context, qd qdVar, jj7 jj7Var, long j, yb2 yb2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = ah7Var;
        this.c = context;
        this.e = qdVar;
        this.f = jj7Var;
        this.b = j;
        this.g = yb2Var;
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
                ah7 ah7Var = (ah7) obj6;
                qd qdVar = (qd) obj5;
                jj7 jj7Var = (jj7) obj4;
                yb2 yb2Var = (yb2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error != null) {
                    if (yb2Var != null) {
                        yb2Var.run();
                    }
                    pl.e3(new we7((Object) ah7Var, (Object) jj7Var, (Object) context, (Object) qdVar, (Object) tL_error, (Object) eVar, (Object) tL_messages_migrateChat, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        pl.e3(new de(qdVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ah7Var.Z3(updates, false);
                    pl.e3(new au6((Object) jj7Var, (Object) updates, this.b, (byte) 5));
                    break;
                }
            default:
                final c3b c3bVar = (c3b) obj6;
                final jic jicVar = (jic) obj5;
                final String str = (String) obj4;
                final stb stbVar = (stb) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                pl.e3(new Runnable() { // from class: s1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        w56 w56Var;
                        c3b c3bVar2 = c3b.this;
                        TLObject tLObject2 = tLObject;
                        jic jicVar2 = jicVar;
                        long j2 = j;
                        String str3 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        stb stbVar2 = stbVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str4 = str2;
                        e Q = LaunchActivity.Q();
                        c41 b0 = !pl.u1(Q) ? c41.b0(Q) : c41.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 == null || !"BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                jicVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, qf6.a0(null, null, 2131743516, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!ah7.s1(c3bVar2.a).j5()) {
                                jicVar2.a(0L, Boolean.FALSE);
                                c3b.d0(context3, stbVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                v4b v4bVar = new v4b(context3, stbVar2, j2, 1, chatInvite2.title, new zt7(c3bVar2, zArr, str4, chatInvite2, jicVar2, (byte) 27), 0L);
                                v4bVar.setOnDismissListener(new z1b((byte) 0, jicVar2, zArr));
                                v4bVar.show();
                                return;
                            }
                        }
                        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                        Utilities.d.b(new y1b(c3bVar2, tL_payments_paymentResult, b2));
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
                        jicVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, qf6.M0(2131744634, null), pl.U2(qf6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null && (w56Var = launchActivity.w0) != null) {
                            w56Var.c(true);
                        }
                        c3bVar2.Q(true);
                        c3bVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ sd7(c3b c3bVar, jic jicVar, long j, String str, Context context, stb stbVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = c3bVar;
        this.e = jicVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = stbVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
