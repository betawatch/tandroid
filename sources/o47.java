// default package

import android.content.Context;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o47(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        a8b a8bVar;
        String d;
        TelephonyManager telephonyManager;
        byte b = this.a;
        byte b2 = 2;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                xl7 xl7Var = (xl7) obj;
                if (xl7Var != null) {
                    xl7Var.a(null);
                    return;
                }
                return;
            case 1:
                q28.e().k(q28.Y4, 0, (TLRPC.Document) obj, 7);
                return;
            case 2:
                ((w67) obj).n = -1;
                return;
            case 3:
                td7 td7Var = (td7) obj;
                td7Var.f();
                td7Var.e(true);
                return;
            case 4:
                final pe7 pe7Var = (pe7) obj;
                boolean z = pe7Var.N;
                boolean z2 = !z;
                ha8 ha8Var = pe7Var.e;
                oe7 oe7Var = pe7Var.b;
                if (oe7Var == null || ha8Var == null) {
                    pe7Var.T = 0;
                    return;
                }
                if (pe7Var.Q && (a8bVar = pe7Var.P) != null && a8bVar.f && !z) {
                    pe7Var.T = 0;
                    return;
                }
                boolean g = pe7Var.g();
                if (z) {
                    int computeVerticalScrollRange = oe7Var.computeVerticalScrollRange();
                    f = (computeVerticalScrollRange - ha8Var.h) + pe7Var.s;
                    if (computeVerticalScrollRange <= 0 && pe7Var.f.K() > 0 && (i = pe7Var.T) < 3) {
                        pe7Var.T = i + 1;
                        pe7Var.o(true);
                        return;
                    }
                } else {
                    f = (-pe7Var.s) - an.M(6.0f);
                }
                pe7Var.T = 0;
                float f2 = pe7Var.w;
                float max = g ? -Math.max(0.0f, f2 - f) : Math.max(0.0f, f2 - f) + (-f2);
                if (!z && !g) {
                    max += oe7Var.computeVerticalScrollOffset();
                }
                final float f3 = max;
                a8b a8bVar2 = pe7Var.P;
                if (a8bVar2 != null) {
                    a8bVar2.d();
                }
                pe7Var.Q = z2;
                final float translationY = oe7Var.getTranslationY();
                final float f4 = pe7Var.R;
                final float f5 = z ? 0.0f : 1.0f;
                if (translationY == f3) {
                    pe7Var.P = null;
                    num = Integer.valueOf(z ? 0 : 8);
                    if (pe7Var.S && !z) {
                        pe7Var.S = false;
                        oe7Var.setLayoutManager(pe7Var.getNeededLayoutManager());
                        pe7Var.N = true;
                        pe7Var.o(true);
                    }
                } else {
                    a8b a8bVar3 = new a8b(new lt4(translationY));
                    b8b b8bVar = new b8b(f3);
                    b8bVar.a(1.0f);
                    b8bVar.b(550.0f);
                    a8bVar3.m = b8bVar;
                    pe7Var.P = a8bVar3;
                    a8bVar3.b(new fz3() { // from class: he7
                        @Override // fz3
                        public final void a(a8b a8bVar4, float f6, float f7) {
                            pe7 pe7Var2 = pe7.this;
                            pe7Var2.b.setTranslationY(f6);
                            pe7Var2.i();
                            float f8 = translationY;
                            pe7Var2.R = an.V1(f4, f5, (f6 - f8) / (f3 - f8));
                        }
                    });
                    if (!z) {
                        pe7Var.P.a(new wa6(pe7Var, z2, b2));
                    }
                    pe7Var.P.a(new ie7());
                    pe7Var.P.h();
                }
                if (num == null || pe7Var.getVisibility() == num.intValue()) {
                    return;
                }
                pe7Var.setVisibility(num.intValue());
                return;
            case 5:
                ((jg7) obj).setVisibility(8);
                return;
            case 6:
                kc8 kc8Var = (kc8) obj;
                kc8Var.C0 = true;
                kc8Var.s();
                return;
            case 7:
                ((di7) ((og7) obj).T).n.f();
                return;
            case 8:
                ((li7) obj).a();
                return;
            case 9:
                an.J3(((vj7) obj).o1);
                return;
            case 10:
                ((aq1) obj).run();
                return;
            case 11:
                bob bobVar = ((aq7) obj).H;
                if (bobVar != null) {
                    bobVar.p(3, true);
                    return;
                }
                return;
            case 12:
                ((xi2) obj).a(null);
                return;
            case 13:
                ((nu7) obj).invalidateSelf();
                return;
            case 14:
                try {
                    ((nw7) obj).c.H(qkf.p());
                    return;
                } catch (Exception e) {
                    flf.e("MultiInputVG", "Error releasing GlObjectsProvider", e);
                    return;
                }
            case 15:
                nw7 nw7Var = (nw7) ((jc5) obj).b;
                nw7Var.d.a(nw7Var.s);
                return;
            case 16:
                itb itbVar = (itb) obj;
                if (itbVar.M) {
                    itbVar.M = false;
                    itbVar.invalidate();
                    return;
                }
                return;
            case 17:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 18:
                ((bx7) obj).invalidateSelf();
                return;
            case 19:
                wy7 wy7Var = (wy7) obj;
                of3 of3Var = (of3) wy7Var.a.get();
                if (of3Var != null) {
                    int h = wy7Var.c.h();
                    pf3 pf3Var = of3Var.a;
                    synchronized (pf3Var) {
                        int i2 = pf3Var.n;
                        if (i2 == 0 || pf3Var.e) {
                            if (i2 != h || pf3Var.o == null) {
                                pf3Var.n = h;
                                if (h == 1 || h == 0 || h == 8) {
                                    return;
                                }
                                if (pf3Var.o == null) {
                                    Context context = pf3Var.a;
                                    String str = ufe.a;
                                    if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                        String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                        if (!TextUtils.isEmpty(networkCountryIso)) {
                                            d = jyf.d(networkCountryIso);
                                            pf3Var.o = d;
                                        }
                                    }
                                    d = jyf.d(Locale.getDefault().getCountry());
                                    pf3Var.o = d;
                                }
                                pf3Var.l = pf3Var.c(h);
                                pf3Var.d.getClass();
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                pf3Var.e(pf3Var.i, pf3Var.g > 0 ? (int) (elapsedRealtime - pf3Var.h) : 0, pf3Var.l);
                                pf3Var.h = elapsedRealtime;
                                pf3Var.i = 0L;
                                pf3Var.k = 0L;
                                pf3Var.j = 0L;
                                m5b m5bVar = pf3Var.f;
                                m5bVar.a.clear();
                                m5bVar.c = -1;
                                m5bVar.d = 0;
                                m5bVar.e = 0;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 20:
                an.J3(((dz7) ((jc5) obj).b).I1);
                return;
            case 21:
                ((i08) obj).requestLayout();
                return;
            case 22:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 23:
                ((g08) obj).l.setVisibility(4);
                return;
            case 24:
                ((lp3) obj).jumpDrawablesToCurrentState();
                return;
            case 25:
                q08 q08Var = (q08) obj;
                q08Var.y = null;
                q08Var.n0(true);
                return;
            case 26:
                ((xm7) obj).a(Boolean.FALSE);
                return;
            case 27:
                ((nj6) obj).setLoading(null);
                return;
            case 28:
                ((q18) obj).c();
                return;
            default:
                ((bx0) obj).a("");
                return;
        }
    }
}
