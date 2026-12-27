// default package

import android.content.Context;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c57(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        z8b z8bVar;
        String d;
        TelephonyManager telephonyManager;
        byte b = this.a;
        byte b2 = 2;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                mm7 mm7Var = (mm7) obj;
                if (mm7Var != null) {
                    mm7Var.a(null);
                    return;
                }
                return;
            case 1:
                e38.e().k(e38.Y4, 0, (TLRPC.Document) obj, 7);
                return;
            case 2:
                ((k77) obj).n = -1;
                return;
            case 3:
                he7 he7Var = (he7) obj;
                he7Var.f();
                he7Var.e(true);
                return;
            case 4:
                final df7 df7Var = (df7) obj;
                boolean z = df7Var.N;
                boolean z2 = !z;
                hb8 hb8Var = df7Var.e;
                cf7 cf7Var = df7Var.b;
                if (cf7Var == null || hb8Var == null) {
                    df7Var.T = 0;
                    return;
                }
                if (df7Var.Q && (z8bVar = df7Var.P) != null && z8bVar.f && !z) {
                    df7Var.T = 0;
                    return;
                }
                boolean g = df7Var.g();
                if (z) {
                    int computeVerticalScrollRange = cf7Var.computeVerticalScrollRange();
                    f = (computeVerticalScrollRange - hb8Var.h) + df7Var.s;
                    if (computeVerticalScrollRange <= 0 && df7Var.f.K() > 0 && (i = df7Var.T) < 3) {
                        df7Var.T = i + 1;
                        df7Var.o(true);
                        return;
                    }
                } else {
                    f = (-df7Var.s) - an.M(6.0f);
                }
                df7Var.T = 0;
                float f2 = df7Var.w;
                float max = g ? -Math.max(0.0f, f2 - f) : Math.max(0.0f, f2 - f) + (-f2);
                if (!z && !g) {
                    max += cf7Var.computeVerticalScrollOffset();
                }
                final float f3 = max;
                z8b z8bVar2 = df7Var.P;
                if (z8bVar2 != null) {
                    z8bVar2.d();
                }
                df7Var.Q = z2;
                final float translationY = cf7Var.getTranslationY();
                final float f4 = df7Var.R;
                final float f5 = z ? 0.0f : 1.0f;
                if (translationY == f3) {
                    df7Var.P = null;
                    num = Integer.valueOf(z ? 0 : 8);
                    if (df7Var.S && !z) {
                        df7Var.S = false;
                        cf7Var.setLayoutManager(df7Var.getNeededLayoutManager());
                        df7Var.N = true;
                        df7Var.o(true);
                    }
                } else {
                    z8b z8bVar3 = new z8b(new mt4(translationY));
                    a9b a9bVar = new a9b(f3);
                    a9bVar.a(1.0f);
                    a9bVar.b(550.0f);
                    z8bVar3.m = a9bVar;
                    df7Var.P = z8bVar3;
                    z8bVar3.b(new gz3() { // from class: ve7
                        @Override // gz3
                        public final void a(z8b z8bVar4, float f6, float f7) {
                            df7 df7Var2 = df7.this;
                            df7Var2.b.setTranslationY(f6);
                            df7Var2.i();
                            float f8 = translationY;
                            df7Var2.R = an.V1(f4, f5, (f6 - f8) / (f3 - f8));
                        }
                    });
                    if (!z) {
                        df7Var.P.a(new ya6(df7Var, z2, b2));
                    }
                    df7Var.P.a(new we7());
                    df7Var.P.h();
                }
                if (num == null || df7Var.getVisibility() == num.intValue()) {
                    return;
                }
                df7Var.setVisibility(num.intValue());
                return;
            case 5:
                ((xg7) obj).setVisibility(8);
                return;
            case 6:
                kd8 kd8Var = (kd8) obj;
                kd8Var.C0 = true;
                kd8Var.s();
                return;
            case 7:
                ((ri7) ((ch7) obj).T).n.f();
                return;
            case 8:
                ((zi7) obj).a();
                return;
            case 9:
                an.J3(((jk7) obj).o1);
                return;
            case 10:
                ((bq1) obj).run();
                return;
            case 11:
                apb apbVar = ((oq7) obj).H;
                if (apbVar != null) {
                    apbVar.p(3, true);
                    return;
                }
                return;
            case 12:
                ((yi2) obj).a(null);
                return;
            case 13:
                ((bv7) obj).invalidateSelf();
                return;
            case 14:
                try {
                    ((bx7) obj).c.H(ylf.p());
                    return;
                } catch (Exception e) {
                    rmf.e("MultiInputVG", "Error releasing GlObjectsProvider", e);
                    return;
                }
            case 15:
                bx7 bx7Var = (bx7) ((kc5) obj).b;
                bx7Var.d.a(bx7Var.s);
                return;
            case 16:
                hub hubVar = (hub) obj;
                if (hubVar.M) {
                    hubVar.M = false;
                    hubVar.invalidate();
                    return;
                }
                return;
            case 17:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 18:
                ((px7) obj).invalidateSelf();
                return;
            case 19:
                kz7 kz7Var = (kz7) obj;
                pf3 pf3Var = (pf3) kz7Var.a.get();
                if (pf3Var != null) {
                    int h = kz7Var.c.h();
                    qf3 qf3Var = pf3Var.a;
                    synchronized (qf3Var) {
                        int i2 = qf3Var.n;
                        if (i2 == 0 || qf3Var.e) {
                            if (i2 != h || qf3Var.o == null) {
                                qf3Var.n = h;
                                if (h == 1 || h == 0 || h == 8) {
                                    return;
                                }
                                if (qf3Var.o == null) {
                                    Context context = qf3Var.a;
                                    String str = ghe.a;
                                    if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                        String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                        if (!TextUtils.isEmpty(networkCountryIso)) {
                                            d = xzf.d(networkCountryIso);
                                            qf3Var.o = d;
                                        }
                                    }
                                    d = xzf.d(Locale.getDefault().getCountry());
                                    qf3Var.o = d;
                                }
                                qf3Var.l = qf3Var.c(h);
                                qf3Var.d.getClass();
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                qf3Var.e(qf3Var.i, qf3Var.g > 0 ? (int) (elapsedRealtime - qf3Var.h) : 0, qf3Var.l);
                                qf3Var.h = elapsedRealtime;
                                qf3Var.i = 0L;
                                qf3Var.k = 0L;
                                qf3Var.j = 0L;
                                l6b l6bVar = qf3Var.f;
                                l6bVar.a.clear();
                                l6bVar.c = -1;
                                l6bVar.d = 0;
                                l6bVar.e = 0;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 20:
                an.J3(((rz7) ((kc5) obj).b).I1);
                return;
            case 21:
                ((w08) obj).requestLayout();
                return;
            case 22:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 23:
                ((u08) obj).l.setVisibility(4);
                return;
            case 24:
                ((mp3) obj).jumpDrawablesToCurrentState();
                return;
            case 25:
                e18 e18Var = (e18) obj;
                e18Var.y = null;
                e18Var.n0(true);
                return;
            case 26:
                ((mn7) obj).a(Boolean.FALSE);
                return;
            case 27:
                ((pj6) obj).setLoading(null);
                return;
            case 28:
                ((e28) obj).c();
                return;
            default:
                ((bx0) obj).a("");
                return;
        }
    }
}
