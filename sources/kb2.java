// default package

import android.accounts.Account;
import android.accounts.AccountManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kb2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        n56 n56Var = (n56) this.b;
        n19 n19Var = (n19) this.c;
        synchronized (n56Var) {
            if (n56Var.b == null) {
                n56Var.a.add(n19Var);
            } else {
                n56Var.b.add(n19Var.get());
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        xe3 xe3Var;
        int i;
        int i2 = 4;
        switch (this.a) {
            case 0:
                lb2 lb2Var = (lb2) this.b;
                oz5 oz5Var = (oz5) this.c;
                lb2Var.y.d.Q = false;
                oz5Var.run();
                return;
            case 1:
                lb2 lb2Var2 = (lb2) this.b;
                pz5 pz5Var = (pz5) this.c;
                lb2Var2.y.d.P = false;
                pz5Var.run();
                return;
            case 2:
                lb2 lb2Var3 = (lb2) this.b;
                Runnable runnable = (Runnable) this.c;
                pb2 pb2Var = lb2Var3.y.d;
                pb2Var.P = false;
                pb2Var.Q = false;
                runnable.run();
                return;
            case 3:
                lb2 lb2Var4 = (lb2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                lb2Var4.h = true;
                lb2Var4.c.setChecked(true);
                return;
            case 4:
                yc2 yc2Var = (yc2) this.b;
                a87 a87Var = (a87) this.c;
                if (yc2Var.Q5 == a87Var && yc2Var.B8 && yc2Var.fb != null) {
                    if (((ej8) jj8.b.get(Long.valueOf(a87Var.F0().id))) == null) {
                        yc2Var.fb.D0(yc2Var, false);
                        return;
                    }
                    yc2Var.G8 = yc2Var.F8;
                    yc2Var.E8 = true;
                    yc2Var.fb.o1(yc2Var, false);
                    return;
                }
                return;
            case 5:
                ((yc2) this.b).Q0.draw((Canvas) this.c);
                return;
            case 6:
                ((yc2) this.b).post(new jc2((yc2) this.c, (byte) 6));
                return;
            case 7:
                ((id2) this.b).a.getMessagesController().O1().k.j((ArrayList) this.c);
                return;
            case 8:
                ((nf2) this.b).b.G0((ArrayList) this.c);
                return;
            case 9:
                ((of2) this.b).b.G0((ArrayList) this.c);
                return;
            case 10:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 11:
                ((of2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 12:
                dg2 dg2Var = (dg2) this.b;
                of2 of2Var = (of2) this.c;
                cg2 cg2Var = dg2Var.f;
                cg2Var.b = System.currentTimeMillis();
                cg2Var.c = true;
                of2Var.onComplete(null);
                return;
            case 13:
                cu0 cu0Var = (cu0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                cu0Var.a(bitmap != null ? new q0d(bitmap, 0, null) : null);
                return;
            case 14:
                ((eh2) this.b).getMessagesController().e3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 15:
                ug2 ug2Var = (ug2) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                eh2 eh2Var = ug2Var.a;
                if (p31.a(eh2Var)) {
                    p31.C(user.first_name, eh2Var).j();
                    return;
                }
                return;
            case 16:
                gh2 gh2Var = (gh2) this.b;
                zh7 zh7Var = (zh7) this.c;
                k41.a(gh2Var.a).b();
                zh7Var.run();
                gh2Var.dismiss();
                return;
            case 17:
                ((oh2) this.b).b0((TLObject) this.c);
                return;
            case 18:
                fk2 fk2Var = (fk2) this.b;
                View view = (View) this.c;
                ek2 ek2Var = (ek2) fk2Var.d;
                if ((fk2Var.a & 2) != 0) {
                    boolean c1 = ek2Var.c1(view, fk2Var.b, fk2Var.c);
                    int i3 = fk2Var.a;
                    if (!c1) {
                        fk2Var.a = i3 | 8;
                        return;
                    }
                    fk2Var.a = i3 & (-3);
                    fk2Var.e = null;
                    view.performHapticFeedback(0);
                    fk2Var.a = (fk2Var.a | 4) & (-11);
                    fk2Var.e = null;
                    return;
                }
                return;
            case 19:
                ((cq2) this.b).a((SpannableString) this.c);
                return;
            case 20:
                lp2 lp2Var = (lp2) this.b;
                gp2 gp2Var = (gp2) this.c;
                lp2Var.getClass();
                lp2Var.presentFragment(ov1.fa(gp2Var.b.id));
                return;
            case 21:
                ((aq2) this.b).p1.presentFragment(ov1.fa(((gp2) this.c).b.id));
                return;
            case 22:
                hy7 hy7Var = (hy7) this.b;
                n19 n19Var = (n19) this.c;
                if (hy7Var.b != hy7.d) {
                    qmb.g("provide() can be called only once.");
                    return;
                }
                synchronized (hy7Var) {
                    xe3Var = hy7Var.a;
                    hy7Var.a = null;
                    hy7Var.b = n19Var;
                }
                xe3Var.f(n19Var);
                return;
            case 23:
                a();
                return;
            case 24:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 25:
                ((v07) this.b).F((xt2) this.c);
                return;
            case 26:
                ((pw2) this.b).j(((Long) this.c).longValue());
                return;
            case 27:
                pw2 pw2Var = (pw2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    pw2Var.f0.add(tL_contact);
                    pw2Var.g0.put(Long.valueOf(user2.id), tL_contact);
                }
                pw2Var.d(true);
                nr7 notificationCenter = pw2Var.getNotificationCenter();
                int i4 = fg7.s5;
                notificationCenter.k(2, 1);
                pw2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            case 28:
                pw2 pw2Var2 = (pw2) this.b;
                fs8 fs8Var = (fs8) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    pw2Var2.a = null;
                    int i5 = 0;
                    while (i5 < accountsByType.length) {
                        Account account = accountsByType[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 >= i2) {
                                i = i2;
                            } else {
                                TLRPC.User f = bgc.h(i6).f();
                                if (f != null) {
                                    i = i2;
                                    if (account.name.equals("" + f.id)) {
                                        accountManager.removeAccount(account, null, null);
                                    }
                                } else {
                                    i = i2;
                                }
                                i6++;
                                i2 = i;
                            }
                        }
                        i5++;
                        i2 = i;
                    }
                } catch (Throwable unused) {
                }
                try {
                    Account account2 = new Account("" + pw2Var2.getUserConfig().e(), "org.telegram.messenger");
                    pw2Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                pw2Var2.getMessagesStorage().a1(new HashMap(), false, true);
                pw2Var2.getMessagesStorage().d1(new ArrayList(), true);
                pw2Var2.b0.clear();
                pw2Var2.f0.clear();
                pw2Var2.g0.clear();
                pw2Var2.h0.clear();
                pw2Var2.j0.clear();
                pw2Var2.i0.clear();
                pw2Var2.c0.clear();
                pw2Var2.d0.clear();
                pw2Var2.e0.clear();
                pw2Var2.x.clear();
                pw2Var2.k0.clear();
                pw2Var2.l0.clear();
                pw2Var2.m0.clear();
                pw2Var2.getNotificationCenter().k(25, new Object[0]);
                pw2Var2.A(0L, false);
                fs8Var.run();
                return;
            default:
                ((pw2) this.b).a((TLRPC.User) this.c);
                return;
        }
    }
}
