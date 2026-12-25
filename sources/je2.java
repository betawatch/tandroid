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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class je2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ je2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        mf6 mf6Var = (mf6) this.b;
        od9 od9Var = (od9) this.c;
        synchronized (mf6Var) {
            if (mf6Var.b == null) {
                mf6Var.a.add(od9Var);
            } else {
                mf6Var.b.add(od9Var.get());
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        dk3 dk3Var;
        int i;
        byte b = 8;
        int i2 = 4;
        switch (this.a) {
            case 0:
                se2 se2Var = (se2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    se2Var.getMessagesController().i4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList = messages_chats.chats;
                    se2Var.w = arrayList;
                    Iterator<TLRPC.Chat> it = arrayList.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (fh2.c0(next) || fh2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                se2Var.x = false;
                se2Var.y = true;
                se2Var.n0();
                return;
            case 1:
                oe2 oe2Var = (oe2) this.b;
                k96 k96Var = (k96) this.c;
                oe2Var.y.d.T = false;
                k96Var.run();
                return;
            case 2:
                oe2 oe2Var2 = (oe2) this.b;
                l96 l96Var = (l96) this.c;
                oe2Var2.y.d.S = false;
                l96Var.run();
                return;
            case 3:
                oe2 oe2Var3 = (oe2) this.b;
                Runnable runnable = (Runnable) this.c;
                se2 se2Var2 = oe2Var3.y.d;
                se2Var2.S = false;
                se2Var2.T = false;
                runnable.run();
                return;
            case 4:
                oe2 oe2Var4 = (oe2) this.b;
                ((TLRPC.Chat) this.c).join_request = true;
                oe2Var4.h = true;
                oe2Var4.c.setChecked(true);
                return;
            case 5:
                dg2 dg2Var = (dg2) this.b;
                qh7 qh7Var = (qh7) this.c;
                if (dg2Var.W5 == qh7Var && dg2Var.J8 && dg2Var.rb != null) {
                    if (((pu8) uu8.b.get(Long.valueOf(qh7Var.I0().id))) == null) {
                        dg2Var.rb.z0(dg2Var, false);
                        return;
                    }
                    dg2Var.O8 = dg2Var.N8;
                    dg2Var.M8 = true;
                    dg2Var.rb.g1(dg2Var, false);
                    return;
                }
                return;
            case 6:
                ((dg2) this.b).T0.draw((Canvas) this.c);
                return;
            case 7:
                ((dg2) this.b).post(new lf2((dg2) this.c, b));
                return;
            case 8:
                ((ng2) this.b).a.getMessagesController().S1().k.j((ArrayList) this.c);
                return;
            case 9:
                ((vi2) this.b).b.H0((ArrayList) this.c);
                return;
            case 10:
                ((wi2) this.b).b.H0((ArrayList) this.c);
                return;
            case 11:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 12:
                ((wi2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 13:
                mj2 mj2Var = (mj2) this.b;
                wi2 wi2Var = (wi2) this.c;
                lj2 lj2Var = mj2Var.f;
                lj2Var.b = System.currentTimeMillis();
                lj2Var.c = true;
                wi2Var.onComplete(null);
                return;
            case 14:
                lw0 lw0Var = (lw0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                lw0Var.a(bitmap != null ? new ohd(bitmap, 0, null) : null);
                return;
            case 15:
                ((ok2) this.b).getMessagesController().j3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 16:
                ek2 ek2Var = (ek2) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                ok2 ok2Var = ek2Var.a;
                if (b61.a(ok2Var)) {
                    b61.C(user.first_name, ok2Var).j();
                    return;
                }
                return;
            case 17:
                sk2 sk2Var = (sk2) this.b;
                pr7 pr7Var = (pr7) this.c;
                w61.a(sk2Var.a).b();
                pr7Var.run();
                sk2Var.dismiss();
                return;
            case 18:
                ((bl2) this.b).j0((TLObject) this.c);
                return;
            case 19:
                rn2 rn2Var = (rn2) this.b;
                View view = (View) this.c;
                qn2 qn2Var = (qn2) rn2Var.d;
                if ((rn2Var.a & 2) != 0) {
                    boolean i0 = qn2Var.i0(view, rn2Var.b, rn2Var.c);
                    int i3 = rn2Var.a;
                    if (!i0) {
                        rn2Var.a = i3 | 8;
                        return;
                    }
                    rn2Var.a = i3 & (-3);
                    rn2Var.e = null;
                    view.performHapticFeedback(0);
                    rn2Var.a = (rn2Var.a | 4) & (-11);
                    rn2Var.e = null;
                    return;
                }
                return;
            case 20:
                ((qt2) this.b).a((SpannableString) this.c);
                return;
            case 21:
                at2 at2Var = (at2) this.b;
                us2 us2Var = (us2) this.c;
                at2Var.getClass();
                at2Var.presentFragment(wx1.oa(us2Var.b.id));
                return;
            case 22:
                ((ot2) this.b).s1.presentFragment(wx1.oa(((us2) this.c).b.id));
                return;
            case 23:
                t98 t98Var = (t98) this.b;
                od9 od9Var = (od9) this.c;
                if (t98Var.b != t98.d) {
                    qac.g("provide() can be called only once.");
                    return;
                }
                synchronized (t98Var) {
                    dk3Var = t98Var.a;
                    t98Var.a = null;
                    t98Var.b = od9Var;
                }
                dk3Var.k(od9Var);
                return;
            case 24:
                a();
                return;
            case 25:
                ((ConferenceCall) this.b).lambda$processUpdates$4((TLRPC.Updates) this.c);
                return;
            case 26:
                ((ma7) this.b).D((rx2) this.c);
                return;
            case 27:
                ((h03) this.b).j(((Long) this.c).longValue());
                return;
            case 28:
                h03 h03Var = (h03) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    TLRPC.User user2 = (TLRPC.User) entry.getKey();
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) entry.getValue();
                    user2.contact = true;
                    h03Var.i0.add(tL_contact);
                    h03Var.j0.put(Long.valueOf(user2.id), tL_contact);
                }
                h03Var.d(true);
                v28 notificationCenter = h03Var.getNotificationCenter();
                int i4 = cq7.A5;
                notificationCenter.k(2, 1);
                h03Var.getNotificationCenter().k(25, new Object[0]);
                return;
            default:
                h03 h03Var2 = (h03) this.b;
                t39 t39Var = (t39) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    h03Var2.a = null;
                    int i5 = 0;
                    while (i5 < accountsByType.length) {
                        Account account = accountsByType[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 >= i2) {
                                i = i2;
                            } else {
                                TLRPC.User f = yuc.h(i6).f();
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
                    Account account2 = new Account("" + h03Var2.getUserConfig().e(), "org.telegram.messenger");
                    h03Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                h03Var2.getMessagesStorage().d1(new HashMap(), false, true);
                h03Var2.getMessagesStorage().g1(new ArrayList(), true);
                h03Var2.e0.clear();
                h03Var2.i0.clear();
                h03Var2.j0.clear();
                h03Var2.k0.clear();
                h03Var2.m0.clear();
                h03Var2.l0.clear();
                h03Var2.f0.clear();
                h03Var2.g0.clear();
                h03Var2.h0.clear();
                h03Var2.x.clear();
                h03Var2.n0.clear();
                h03Var2.o0.clear();
                h03Var2.p0.clear();
                h03Var2.getNotificationCenter().k(25, new Object[0]);
                h03Var2.A(0L, false);
                t39Var.run();
                return;
        }
    }
}
