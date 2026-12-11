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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class df7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ df7(li7 li7Var, Context context, ce ceVar, tk7 tk7Var, long j, bc2 bc2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = li7Var;
        this.c = context;
        this.e = ceVar;
        this.f = tk7Var;
        this.b = j;
        this.g = bc2Var;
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
                li7 li7Var = (li7) obj6;
                ce ceVar = (ce) obj5;
                tk7 tk7Var = (tk7) obj4;
                bc2 bc2Var = (bc2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error != null) {
                    if (bc2Var != null) {
                        bc2Var.run();
                    }
                    am.f3(new eg7((Object) li7Var, (Object) tk7Var, (Object) context, (Object) ceVar, (Object) tL_error, (Object) eVar, (Object) tL_messages_migrateChat, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        am.f3(new pe(ceVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    li7Var.Z3(updates, false);
                    am.f3(new jv6((Object) tk7Var, (Object) updates, this.b, (byte) 5));
                    break;
                }
            default:
                final o5b o5bVar = (o5b) obj6;
                final qkc qkcVar = (qkc) obj5;
                final String str = (String) obj4;
                final ewb ewbVar = (ewb) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                am.f3(new Runnable() { // from class: f4b
                    @Override // java.lang.Runnable
                    public final void run() {
                        o76 o76Var;
                        o5b o5bVar2 = o5b.this;
                        TLObject tLObject2 = tLObject;
                        qkc qkcVar2 = qkcVar;
                        long j2 = j;
                        String str3 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        ewb ewbVar2 = ewbVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str4 = str2;
                        e Q = LaunchActivity.Q();
                        m41 b0 = !am.v1(Q) ? m41.b0(Q) : m41.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 == null || !"BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                qkcVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, jh6.a0(null, null, 2131743452, tL_error2 != null ? tL_error2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!li7.s1(o5bVar2.a).j5()) {
                                qkcVar2.a(0L, Boolean.FALSE);
                                o5b.d0(context3, ewbVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                i7b i7bVar = new i7b(context3, ewbVar2, j2, 1, chatInvite2.title, new w78((Object) o5bVar2, (Object) zArr, (Object) str4, (Object) chatInvite2, (Object) qkcVar2, (byte) 28), 0L);
                                i7bVar.setOnDismissListener(new m4b((byte) 0, qkcVar2, zArr));
                                i7bVar.show();
                                return;
                            }
                        }
                        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                        Utilities.d.b(new l4b(o5bVar2, tL_payments_paymentResult, b2));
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
                        qkcVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, jh6.M0(2131744570, null), am.V2(jh6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.I1;
                        if (launchActivity != null && (o76Var = launchActivity.w0) != null) {
                            o76Var.c(true);
                        }
                        o5bVar2.Q(true);
                        o5bVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ df7(o5b o5bVar, qkc qkcVar, long j, String str, Context context, ewb ewbVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = o5bVar;
        this.e = qkcVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = ewbVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
