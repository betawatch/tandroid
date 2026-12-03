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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rd7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ rd7(yg7 yg7Var, Context context, pd pdVar, ij7 ij7Var, long j, xb2 xb2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = yg7Var;
        this.c = context;
        this.e = pdVar;
        this.f = ij7Var;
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
                yg7 yg7Var = (yg7) obj6;
                pd pdVar = (pd) obj5;
                ij7 ij7Var = (ij7) obj4;
                xb2 xb2Var = (xb2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error != null) {
                    if (xb2Var != null) {
                        xb2Var.run();
                    }
                    ol.d3(new ue7((Object) yg7Var, (Object) ij7Var, (Object) context, (Object) pdVar, (Object) tL_error, (Object) eVar, (Object) tL_messages_migrateChat, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        ol.d3(new ce(pdVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    yg7Var.X3(updates, false);
                    ol.d3(new yt6((Object) ij7Var, (Object) updates, this.b, (byte) 6));
                    break;
                }
            default:
                final b3b b3bVar = (b3b) obj6;
                final iic iicVar = (iic) obj5;
                final String str = (String) obj4;
                final rtb rtbVar = (rtb) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                ol.d3(new Runnable() { // from class: r1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        u56 u56Var;
                        b3b b3bVar2 = b3b.this;
                        TLObject tLObject2 = tLObject;
                        iic iicVar2 = iicVar;
                        long j2 = j;
                        String str3 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        rtb rtbVar2 = rtbVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str4 = str2;
                        e Q = LaunchActivity.Q();
                        b41 b0 = !ol.t1(Q) ? b41.b0(Q) : b41.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 == null || !"BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                iicVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, of6.a0(null, null, 2131743519, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!yg7.s1(b3bVar2.a).h5()) {
                                iicVar2.a(0L, Boolean.FALSE);
                                b3b.d0(context3, rtbVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                u4b u4bVar = new u4b(context3, rtbVar2, j2, 1, chatInvite2.title, new yt7(b3bVar2, zArr, str4, chatInvite2, iicVar2, (byte) 27), 0L);
                                u4bVar.setOnDismissListener(new y1b((byte) 0, iicVar2, zArr));
                                u4bVar.show();
                                return;
                            }
                        }
                        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                        Utilities.d.c(new x1b(b3bVar2, tL_payments_paymentResult, b2));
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
                        iicVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, of6.M0(2131744637, null), ol.T2(of6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null && (u56Var = launchActivity.w0) != null) {
                            u56Var.c(true);
                        }
                        b3bVar2.Q(true);
                        b3bVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ rd7(b3b b3bVar, iic iicVar, long j, String str, Context context, rtb rtbVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = b3bVar;
        this.e = iicVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = rtbVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
