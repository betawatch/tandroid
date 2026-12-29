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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ac2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ac2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        j96 j96Var = (j96) this.b;
        f79 f79Var = (f79) this.c;
        synchronized (j96Var) {
            if (j96Var.b == null) {
                j96Var.a.add(f79Var);
            } else {
                j96Var.b.add(f79Var.get());
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ch3 ch3Var;
        int i;
        byte b = 8;
        int i2 = 4;
        switch (this.a) {
            case 0:
                ec2 ec2Var = (ec2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof odd) {
                    odd oddVar = (odd) tLObject;
                    ec2Var.getMessagesController().h4(oddVar.chats, false);
                    ArrayList<bxb> arrayList = oddVar.chats;
                    ec2Var.w = arrayList;
                    Iterator<bxb> it = arrayList.iterator();
                    while (it.hasNext()) {
                        bxb next = it.next();
                        if (qe2.c0(next) || qe2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                ec2Var.x = false;
                ec2Var.y = true;
                ec2Var.o0();
                return;
            case 1:
                lb2 lb2Var = (lb2) this.b;
                k36 k36Var = (k36) this.c;
                ((ec2) ((n82) lb2Var.H).e).S = false;
                k36Var.run();
                return;
            case 2:
                lb2 lb2Var2 = (lb2) this.b;
                j36 j36Var = (j36) this.c;
                ((ec2) ((n82) lb2Var2.H).e).T = false;
                j36Var.run();
                return;
            case 3:
                lb2 lb2Var3 = (lb2) this.b;
                Runnable runnable = (Runnable) this.c;
                ec2 ec2Var2 = (ec2) ((n82) lb2Var3.H).e;
                ec2Var2.S = false;
                ec2Var2.T = false;
                runnable.run();
                return;
            case 4:
                lb2 lb2Var4 = (lb2) this.b;
                ((bxb) this.c).join_request = true;
                lb2Var4.h = true;
                lb2Var4.c.setChecked(true);
                return;
            case 5:
                pd2 pd2Var = (pd2) this.b;
                dc7 dc7Var = (dc7) this.c;
                if (pd2Var.W5 == dc7Var && pd2Var.J8 && pd2Var.Eb != null) {
                    if (((to8) yo8.b.get(Long.valueOf(dc7Var.I0().id))) == null) {
                        pd2Var.Eb.G0(pd2Var, false);
                        return;
                    }
                    pd2Var.O8 = pd2Var.N8;
                    pd2Var.M8 = true;
                    pd2Var.Eb.s1(pd2Var, false);
                    return;
                }
                return;
            case 6:
                ((pd2) this.b).T0.draw((Canvas) this.c);
                return;
            case 7:
                ((pd2) this.b).post(new xc2((pd2) this.c, b));
                return;
            case 8:
                ((zd2) this.b).a.getMessagesController().S1().k.j((ArrayList) this.c);
                return;
            case 9:
                ((eg2) this.b).b.H0((ArrayList) this.c);
                return;
            case 10:
                ((fg2) this.b).b.H0((ArrayList) this.c);
                return;
            case 11:
                ((ResultCallback) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 12:
                ((fg2) this.b).onError((TLRPC.TL_error) this.c);
                return;
            case 13:
                tg2 tg2Var = (tg2) this.b;
                fg2 fg2Var = (fg2) this.c;
                sg2 sg2Var = tg2Var.f;
                sg2Var.b = System.currentTimeMillis();
                sg2Var.c = true;
                fg2Var.onComplete(null);
                return;
            case 14:
                hv0 hv0Var = (hv0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                hv0Var.a(bitmap != null ? new kwf(bitmap, 0, null) : null);
                return;
            case 15:
                ((vh2) this.b).getMessagesController().h3(0, ((y1d) this.c).chats.get(0).id, true);
                return;
            case 16:
                mh2 mh2Var = (mh2) this.b;
                k2d k2dVar = (k2d) this.c;
                vh2 vh2Var = mh2Var.a;
                if (v41.a(vh2Var)) {
                    v41.C(k2dVar.first_name, vh2Var).j();
                    return;
                }
                return;
            case 17:
                zh2 zh2Var = (zh2) this.b;
                yl7 yl7Var = (yl7) this.c;
                q51.a(zh2Var.a).b();
                yl7Var.run();
                zh2Var.dismiss();
                return;
            case 18:
                ((ii2) this.b).k0((TLObject) this.c);
                return;
            case 19:
                wk2 wk2Var = (wk2) this.b;
                View view = (View) this.c;
                vk2 vk2Var = (vk2) wk2Var.d;
                if ((wk2Var.a & 2) != 0) {
                    boolean J0 = vk2Var.J0(view, wk2Var.b, wk2Var.c);
                    int i3 = wk2Var.a;
                    if (!J0) {
                        wk2Var.a = i3 | 8;
                        return;
                    }
                    wk2Var.a = i3 & (-3);
                    wk2Var.e = null;
                    view.performHapticFeedback(0);
                    wk2Var.a = (wk2Var.a | 4) & (-11);
                    wk2Var.e = null;
                    return;
                }
                return;
            case 20:
                ((wq2) this.b).a((SpannableString) this.c);
                return;
            case 21:
                gq2 gq2Var = (gq2) this.b;
                aq2 aq2Var = (aq2) this.c;
                gq2Var.getClass();
                gq2Var.presentFragment(yv1.ra(aq2Var.b.id));
                return;
            case 22:
                ((uq2) this.b).s1.presentFragment(yv1.ra(((aq2) this.c).b.id));
                return;
            case 23:
                m48 m48Var = (m48) this.b;
                f79 f79Var = (f79) this.c;
                if (m48Var.b != m48.d) {
                    rfe.b("provide() can be called only once.");
                    return;
                }
                synchronized (m48Var) {
                    ch3Var = m48Var.a;
                    m48Var.a = null;
                    m48Var.b = f79Var;
                }
                ch3Var.g(f79Var);
                return;
            case 24:
                a();
                return;
            case 25:
                ((ConferenceCall) this.b).lambda$processUpdates$4((y1d) this.c);
                return;
            case 26:
                ((cl2) this.b).p((uu2) this.c);
                return;
            case 27:
                ((jx2) this.b).j(((Long) this.c).longValue());
                return;
            case 28:
                jx2 jx2Var = (jx2) this.b;
                for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
                    k2d k2dVar2 = (k2d) entry.getKey();
                    zzb zzbVar = (zzb) entry.getValue();
                    k2dVar2.contact = true;
                    jx2Var.i0.add(zzbVar);
                    jx2Var.j0.put(Long.valueOf(k2dVar2.id), zzbVar);
                }
                jx2Var.d(true);
                ex7 notificationCenter = jx2Var.getNotificationCenter();
                int i4 = mk7.A5;
                notificationCenter.k(2, 1);
                jx2Var.getNotificationCenter().k(25, new Object[0]);
                return;
            default:
                jx2 jx2Var2 = (jx2) this.b;
                ux8 ux8Var = (ux8) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    jx2Var2.a = null;
                    int i5 = 0;
                    while (i5 < accountsByType.length) {
                        Account account = accountsByType[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 >= i2) {
                                i = i2;
                            } else {
                                k2d f = t9f.h(i6).f();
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
                    Account account2 = new Account("" + jx2Var2.getUserConfig().e(), "org.telegram.messenger");
                    jx2Var2.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                jx2Var2.getMessagesStorage().f1(new HashMap(), false, true);
                jx2Var2.getMessagesStorage().i1(new ArrayList(), true);
                jx2Var2.e0.clear();
                jx2Var2.i0.clear();
                jx2Var2.j0.clear();
                jx2Var2.k0.clear();
                jx2Var2.m0.clear();
                jx2Var2.l0.clear();
                jx2Var2.f0.clear();
                jx2Var2.g0.clear();
                jx2Var2.h0.clear();
                jx2Var2.x.clear();
                jx2Var2.n0.clear();
                jx2Var2.o0.clear();
                jx2Var2.p0.clear();
                jx2Var2.getNotificationCenter().k(25, new Object[0]);
                jx2Var2.A(0L, false);
                ux8Var.run();
                return;
        }
    }
}
