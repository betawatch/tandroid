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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nd2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        ge6 ge6Var = (ge6) this.b;
        vc9 vc9Var = (vc9) this.c;
        synchronized (ge6Var) {
            if (ge6Var.b == null) {
                ge6Var.a.add(vc9Var);
            } else {
                ge6Var.b.add(vc9Var.get());
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        aj3 aj3Var;
        int i;
        byte b = 8;
        int i2 = 4;
        switch (this.a) {
            case 0:
                od2 od2Var = (od2) this.b;
                f86 f86Var = (f86) this.c;
                od2Var.y.d.T = false;
                f86Var.run();
                return;
            case 1:
                od2 od2Var2 = (od2) this.b;
                g86 g86Var = (g86) this.c;
                od2Var2.y.d.S = false;
                g86Var.run();
                return;
            case 2:
                od2 od2Var3 = (od2) this.b;
                Runnable runnable = (Runnable) this.c;
                sd2 sd2Var = od2Var3.y.d;
                sd2Var.S = false;
                sd2Var.T = false;
                runnable.run();
                return;
            case 3:
                od2 od2Var4 = (od2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                od2Var4.h = true;
                od2Var4.c.setChecked(true);
                return;
            case 4:
                bf2 bf2Var = (bf2) this.b;
                ug7 ug7Var = (ug7) this.c;
                if (bf2Var.W5 == ug7Var && bf2Var.J8 && bf2Var.rb != null) {
                    if (((du8) iu8.b.get(Long.valueOf(ug7Var.F0().id))) == null) {
                        bf2Var.rb.B0(bf2Var, false);
                        return;
                    }
                    bf2Var.O8 = bf2Var.N8;
                    bf2Var.M8 = true;
                    bf2Var.rb.k1(bf2Var, false);
                    return;
                }
                return;
            case 5:
                ((bf2) this.b).T0.draw((Canvas) this.c);
                return;
            case 6:
                ((bf2) this.b).post(new le2((bf2) this.c, b));
                return;
            case 7:
                ((lf2) this.b).a.getMessagesController().O1().k.j((ArrayList) this.c);
                return;
            case 8:
                ((uh2) this.b).b.G0((ArrayList) this.c);
                return;
            case 9:
                ((vh2) this.b).b.G0((ArrayList) this.c);
                return;
            case 10:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 11:
                ((vh2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 12:
                ki2 ki2Var = (ki2) this.b;
                vh2 vh2Var = (vh2) this.c;
                ji2 ji2Var = ki2Var.f;
                ji2Var.b = System.currentTimeMillis();
                ji2Var.c = true;
                vh2Var.onComplete(null);
                return;
            case 13:
                nv0 nv0Var = (nv0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                nv0Var.a(bitmap != null ? new jgd(bitmap, 0, null) : null);
                return;
            case 14:
                ((mj2) this.b).getMessagesController().e3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 15:
                cj2 cj2Var = (cj2) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                mj2 mj2Var = cj2Var.a;
                if (d51.a(mj2Var)) {
                    d51.C(user.first_name, mj2Var).j();
                    return;
                }
                return;
            case 16:
                qj2 qj2Var = (qj2) this.b;
                do7 do7Var = (do7) this.c;
                y51.a(qj2Var.a).b();
                do7Var.run();
                qj2Var.dismiss();
                return;
            case 17:
                ((zj2) this.b).j0((TLObject) this.c);
                return;
            case 18:
                qm2 qm2Var = (qm2) this.b;
                View view = (View) this.c;
                pm2 pm2Var = (pm2) qm2Var.d;
                if ((qm2Var.a & 2) != 0) {
                    boolean d0 = pm2Var.d0(view, qm2Var.b, qm2Var.c);
                    int i3 = qm2Var.a;
                    if (!d0) {
                        qm2Var.a = i3 | 8;
                        return;
                    }
                    qm2Var.a = i3 & (-3);
                    qm2Var.e = null;
                    view.performHapticFeedback(0);
                    qm2Var.a = (qm2Var.a | 4) & (-11);
                    qm2Var.e = null;
                    return;
                }
                return;
            case 19:
                ((ps2) this.b).a((SpannableString) this.c);
                return;
            case 20:
                yr2 yr2Var = (yr2) this.b;
                tr2 tr2Var = (tr2) this.c;
                yr2Var.getClass();
                yr2Var.presentFragment(zw1.ka(tr2Var.b.id));
                return;
            case 21:
                ((ns2) this.b).s1.presentFragment(zw1.ka(((tr2) this.c).b.id));
                return;
            case 22:
                b98 b98Var = (b98) this.b;
                vc9 vc9Var = (vc9) this.c;
                if (b98Var.b != b98.d) {
                    wzb.b("provide() can be called only once.");
                    return;
                }
                synchronized (b98Var) {
                    aj3Var = b98Var.a;
                    b98Var.a = null;
                    b98Var.b = vc9Var;
                }
                aj3Var.g(vc9Var);
                return;
            case 23:
                a();
                return;
            case 24:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 25:
                ((p97) this.b).C((qw2) this.c);
                return;
            case 26:
                ((gz2) this.b).j(((Long) this.c).longValue());
                return;
            case 27:
                gz2 gz2Var = (gz2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    gz2Var.i0.add(tL_contact);
                    gz2Var.j0.put(Long.valueOf(user2.id), tL_contact);
                }
                gz2Var.d(true);
                v18 notificationCenter = gz2Var.getNotificationCenter();
                int i4 = ep7.z5;
                notificationCenter.k(2, 1);
                gz2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            case 28:
                gz2 gz2Var2 = (gz2) this.b;
                f39 f39Var = (f39) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    gz2Var2.a = null;
                    int i5 = 0;
                    while (i5 < accountsByType.length) {
                        Account account = accountsByType[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 >= i2) {
                                i = i2;
                            } else {
                                TLRPC.User f = ztc.h(i6).f();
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
                    Account account2 = new Account("" + gz2Var2.getUserConfig().e(), "org.telegram.messenger");
                    gz2Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                gz2Var2.getMessagesStorage().d1(new HashMap(), false, true);
                gz2Var2.getMessagesStorage().g1(new ArrayList(), true);
                gz2Var2.e0.clear();
                gz2Var2.i0.clear();
                gz2Var2.j0.clear();
                gz2Var2.k0.clear();
                gz2Var2.m0.clear();
                gz2Var2.l0.clear();
                gz2Var2.f0.clear();
                gz2Var2.g0.clear();
                gz2Var2.h0.clear();
                gz2Var2.x.clear();
                gz2Var2.n0.clear();
                gz2Var2.o0.clear();
                gz2Var2.p0.clear();
                gz2Var2.getNotificationCenter().k(25, new Object[0]);
                gz2Var2.A(0L, false);
                f39Var.run();
                return;
            default:
                ((gz2) this.b).a((TLRPC.User) this.c);
                return;
        }
    }
}
