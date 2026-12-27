// default package

import android.accounts.Account;
import android.accounts.AccountManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class be2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ be2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        ff6 ff6Var = (ff6) this.b;
        kd9 kd9Var = (kd9) this.c;
        synchronized (ff6Var) {
            if (ff6Var.b == null) {
                ff6Var.a.add(kd9Var);
            } else {
                ff6Var.b.add(kd9Var.get());
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        vj3 vj3Var;
        int i;
        byte b = 8;
        int i2 = 4;
        switch (this.a) {
            case 0:
                ke2 ke2Var = (ke2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof yjc) {
                    yjc yjcVar = (yjc) tLObject;
                    ke2Var.getMessagesController().j4(yjcVar.chats, false);
                    ArrayList<TLRPC.Chat> arrayList = yjcVar.chats;
                    ke2Var.w = arrayList;
                    Iterator<TLRPC.Chat> it = arrayList.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (xg2.c0(next) || xg2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                ke2Var.x = false;
                ke2Var.y = true;
                ke2Var.o0();
                return;
            case 1:
                ge2 ge2Var = (ge2) this.b;
                d96 d96Var = (d96) this.c;
                ge2Var.y.d.T = false;
                d96Var.run();
                return;
            case 2:
                ge2 ge2Var2 = (ge2) this.b;
                e96 e96Var = (e96) this.c;
                ge2Var2.y.d.S = false;
                e96Var.run();
                return;
            case 3:
                ge2 ge2Var3 = (ge2) this.b;
                Runnable runnable = (Runnable) this.c;
                ke2 ke2Var2 = ge2Var3.y.d;
                ke2Var2.S = false;
                ke2Var2.T = false;
                runnable.run();
                return;
            case 4:
                ge2 ge2Var4 = (ge2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                ge2Var4.h = true;
                ge2Var4.c.setChecked(true);
                return;
            case 5:
                vf2 vf2Var = (vf2) this.b;
                hh7 hh7Var = (hh7) this.c;
                if (vf2Var.W5 == hh7Var && vf2Var.J8 && vf2Var.rb != null) {
                    if (((lu8) qu8.b.get(Long.valueOf(hh7Var.I0().id))) == null) {
                        vf2Var.rb.A0(vf2Var, false);
                        return;
                    }
                    vf2Var.O8 = vf2Var.N8;
                    vf2Var.M8 = true;
                    vf2Var.rb.k1(vf2Var, false);
                    return;
                }
                return;
            case 6:
                ((vf2) this.b).T0.draw((Canvas) this.c);
                return;
            case 7:
                ((vf2) this.b).post(new df2((vf2) this.c, b));
                return;
            case 8:
                ((fg2) this.b).a.getMessagesController().S1().k.j((ArrayList) this.c);
                return;
            case 9:
                ((ni2) this.b).b.H0((ArrayList) this.c);
                return;
            case 10:
                ((oi2) this.b).b.H0((ArrayList) this.c);
                return;
            case 11:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 12:
                ((oi2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 13:
                ej2 ej2Var = (ej2) this.b;
                oi2 oi2Var = (oi2) this.c;
                dj2 dj2Var = ej2Var.f;
                dj2Var.b = System.currentTimeMillis();
                dj2Var.c = true;
                oi2Var.onComplete(null);
                return;
            case 14:
                hw0 hw0Var = (hw0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                hw0Var.a(bitmap != null ? new q0f(bitmap, 0, null) : null);
                return;
            case 15:
                ((gk2) this.b).getMessagesController().j3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 16:
                wj2 wj2Var = (wj2) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                gk2 gk2Var = wj2Var.a;
                if (w51.a(gk2Var)) {
                    w51.C(user.first_name, gk2Var).j();
                    return;
                }
                return;
            case 17:
                kk2 kk2Var = (kk2) this.b;
                jr7 jr7Var = (jr7) this.c;
                r61.a(kk2Var.a).b();
                jr7Var.run();
                kk2Var.dismiss();
                return;
            case 18:
                ((tk2) this.b).k0((TLObject) this.c);
                return;
            case 19:
                kn2 kn2Var = (kn2) this.b;
                View view = (View) this.c;
                jn2 jn2Var = (jn2) kn2Var.d;
                if ((kn2Var.a & 2) != 0) {
                    boolean I = jn2Var.I(view, kn2Var.b, kn2Var.c);
                    int i3 = kn2Var.a;
                    if (!I) {
                        kn2Var.a = i3 | 8;
                        return;
                    }
                    kn2Var.a = i3 & (-3);
                    kn2Var.e = null;
                    view.performHapticFeedback(0);
                    kn2Var.a = (kn2Var.a | 4) & (-11);
                    kn2Var.e = null;
                    return;
                }
                return;
            case 20:
                ((jt2) this.b).a((SpannableString) this.c);
                return;
            case 21:
                ts2 ts2Var = (ts2) this.b;
                ns2 ns2Var = (ns2) this.c;
                ts2Var.getClass();
                ts2Var.presentFragment(qx1.ra(ns2Var.b.id));
                return;
            case 22:
                ((ht2) this.b).s1.presentFragment(qx1.ra(((ns2) this.c).b.id));
                return;
            case 23:
                o98 o98Var = (o98) this.b;
                kd9 kd9Var = (kd9) this.c;
                if (o98Var.b != o98.d) {
                    ujd.b("provide() can be called only once.");
                    return;
                }
                synchronized (o98Var) {
                    vj3Var = o98Var.a;
                    o98Var.a = null;
                    o98Var.b = kd9Var;
                }
                vj3Var.g(kd9Var);
                return;
            case 24:
                a();
                return;
            case 25:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 26:
                ((fa7) this.b).D((kx2) this.c);
                return;
            case 27:
                ((a03) this.b).j(((Long) this.c).longValue());
                return;
            case 28:
                a03 a03Var = (a03) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    a03Var.i0.add(tL_contact);
                    a03Var.j0.put(Long.valueOf(user2.id), tL_contact);
                }
                a03Var.d(true);
                q28 notificationCenter = a03Var.getNotificationCenter();
                int i4 = wp7.A5;
                notificationCenter.k(2, 1);
                a03Var.getNotificationCenter().k(25, new Object[0]);
                return;
            default:
                a03 a03Var2 = (a03) this.b;
                o39 o39Var = (o39) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    a03Var2.a = null;
                    int i5 = 0;
                    while (i5 < accountsByType.length) {
                        Account account = accountsByType[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 >= i2) {
                                i = i2;
                            } else {
                                TLRPC.User f = aee.h(i6).f();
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
                    Account account2 = new Account("" + a03Var2.getUserConfig().e(), "org.telegram.messenger");
                    a03Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                a03Var2.getMessagesStorage().e1(new HashMap(), false, true);
                a03Var2.getMessagesStorage().h1(new ArrayList(), true);
                a03Var2.e0.clear();
                a03Var2.i0.clear();
                a03Var2.j0.clear();
                a03Var2.k0.clear();
                a03Var2.m0.clear();
                a03Var2.l0.clear();
                a03Var2.f0.clear();
                a03Var2.g0.clear();
                a03Var2.h0.clear();
                a03Var2.x.clear();
                a03Var2.n0.clear();
                a03Var2.o0.clear();
                a03Var2.p0.clear();
                a03Var2.getNotificationCenter().k(25, new Object[0]);
                a03Var2.A(0L, false);
                o39Var.run();
                return;
        }
    }
}
