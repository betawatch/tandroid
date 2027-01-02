// default package

import android.content.Context;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ht6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ht6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        eoa eoaVar;
        String d;
        TelephonyManager telephonyManager;
        byte b = this.a;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                q97 q97Var = (q97) obj;
                if (q97Var != null) {
                    q97Var.a(null);
                    return;
                }
                return;
            case 1:
                ((u31) obj).f();
                return;
            case 2:
                ((pv6) obj).n = -1;
                return;
            case 3:
                j27 j27Var = (j27) obj;
                j27Var.f();
                j27Var.e(true);
                return;
            case 4:
                final b37 b37Var = (b37) obj;
                boolean z = b37Var.N;
                boolean z2 = !z;
                hy7 hy7Var = b37Var.e;
                a37 a37Var = b37Var.b;
                if (a37Var == null || hy7Var == null) {
                    b37Var.T = 0;
                    return;
                }
                if (b37Var.Q && (eoaVar = b37Var.P) != null && eoaVar.f && !z) {
                    b37Var.T = 0;
                    return;
                }
                boolean g = b37Var.g();
                if (z) {
                    int computeVerticalScrollRange = a37Var.computeVerticalScrollRange();
                    float f2 = (computeVerticalScrollRange - hy7Var.h) + b37Var.s;
                    if (computeVerticalScrollRange <= 0 && b37Var.f.K() > 0 && (i = b37Var.T) < 3) {
                        b37Var.T = i + 1;
                        b37Var.o(true);
                        return;
                    }
                    f = f2;
                } else {
                    f = (-b37Var.s) - pm.M(6.0f);
                }
                b37Var.T = 0;
                float f3 = b37Var.w;
                float max = g ? -Math.max(0.0f, f3 - f) : Math.max(0.0f, f3 - f) + (-f3);
                if (!z && !g) {
                    max += a37Var.computeVerticalScrollOffset();
                }
                final float f4 = max;
                eoa eoaVar2 = b37Var.P;
                if (eoaVar2 != null) {
                    eoaVar2.d();
                }
                b37Var.Q = z2;
                final float translationY = a37Var.getTranslationY();
                final float f5 = b37Var.R;
                final float f6 = z ? 0.0f : 1.0f;
                if (translationY == f4) {
                    b37Var.P = null;
                    num = Integer.valueOf(z ? 0 : 8);
                    if (b37Var.S && !z) {
                        b37Var.S = false;
                        a37Var.setLayoutManager(b37Var.getNeededLayoutManager());
                        b37Var.N = true;
                        b37Var.o(true);
                    }
                } else {
                    eoa eoaVar3 = new eoa(new jl4(translationY));
                    foa foaVar = new foa(f4);
                    foaVar.a(1.0f);
                    foaVar.b(550.0f);
                    eoaVar3.m = foaVar;
                    b37Var.P = eoaVar3;
                    eoaVar3.b(new gt3() { // from class: v27
                        @Override // gt3
                        public final void a(eoa eoaVar4, float f7, float f8) {
                            b37 b37Var2 = b37.this;
                            b37Var2.b.setTranslationY(f7);
                            b37Var2.i();
                            float f9 = translationY;
                            b37Var2.R = pm.V1(f5, f6, (f7 - f9) / (f4 - f9));
                        }
                    });
                    if (!z) {
                        b37Var.P.a(new pz5(b37Var, z2, (byte) 2));
                    }
                    b37Var.P.a(new w27());
                    b37Var.P.h();
                }
                if (num == null || b37Var.getVisibility() == num.intValue()) {
                    return;
                }
                b37Var.setVisibility(num.intValue());
                return;
            case 5:
                ((s47) obj).setVisibility(8);
                return;
            case 6:
                j08 j08Var = (j08) obj;
                j08Var.C0 = true;
                j08Var.s();
                return;
            case 7:
                ((f67) ((qv) obj).T).n.f();
                return;
            case 8:
                ((m67) obj).a();
                return;
            case 9:
                pm.J3(((r77) obj).o1);
                return;
            case 10:
                ((sn1) obj).run();
                return;
            case 11:
                b3b b3bVar = ((vd7) obj).H;
                if (b3bVar != null) {
                    b3bVar.p(3, true);
                    return;
                }
                return;
            case 12:
                ((fe2) obj).a(null);
                return;
            case 13:
                ((ii7) obj).invalidateSelf();
                return;
            case 14:
                try {
                    ((ik7) obj).c.E(kng.p());
                    return;
                } catch (Exception e) {
                    dog.e("MultiInputVG", "Error releasing GlObjectsProvider", e);
                    return;
                }
            case 15:
                ik7 ik7Var = (ik7) ((ya3) obj).b;
                ik7Var.d.a(ik7Var.s);
                return;
            case 16:
                b8b b8bVar = (b8b) obj;
                if (b8bVar.M) {
                    b8bVar.M = false;
                    b8bVar.invalidate();
                    return;
                }
                return;
            case 17:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 18:
                ((wk7) obj).invalidateSelf();
                return;
            case 19:
                pm7 pm7Var = (pm7) obj;
                z93 z93Var = (z93) pm7Var.a.get();
                if (z93Var != null) {
                    int h = pm7Var.c.h();
                    aa3 aa3Var = z93Var.a;
                    synchronized (aa3Var) {
                        int i2 = aa3Var.n;
                        if (i2 == 0 || aa3Var.e) {
                            if (i2 != h || aa3Var.o == null) {
                                aa3Var.n = h;
                                if (h == 1 || h == 0 || h == 8) {
                                    return;
                                }
                                if (aa3Var.o == null) {
                                    Context context = aa3Var.a;
                                    String str = ojf.a;
                                    if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                        String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                        if (!TextUtils.isEmpty(networkCountryIso)) {
                                            d = k1h.d(networkCountryIso);
                                            aa3Var.o = d;
                                        }
                                    }
                                    d = k1h.d(Locale.getDefault().getCountry());
                                    aa3Var.o = d;
                                }
                                aa3Var.l = aa3Var.c(h);
                                aa3Var.d.getClass();
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                aa3Var.e(aa3Var.i, aa3Var.g > 0 ? (int) (elapsedRealtime - aa3Var.h) : 0, aa3Var.l);
                                aa3Var.h = elapsedRealtime;
                                aa3Var.i = 0L;
                                aa3Var.k = 0L;
                                aa3Var.j = 0L;
                                qla qlaVar = aa3Var.f;
                                qlaVar.a.clear();
                                qlaVar.c = -1;
                                qlaVar.d = 0;
                                qlaVar.e = 0;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 20:
                pm.J3(((xm7) ((vm7) obj).b).I1);
                return;
            case 21:
                ((co7) obj).requestLayout();
                return;
            case 22:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 23:
                ((ao7) obj).l.setVisibility(4);
                return;
            case 24:
                ((rj3) obj).jumpDrawablesToCurrentState();
                return;
            case 25:
                jo7 jo7Var = (jo7) obj;
                jo7Var.y = null;
                jo7Var.l0(true);
                return;
            case 26:
                ((rq6) obj).a(Boolean.FALSE);
                return;
            case 27:
                ((x76) obj).setLoading(null);
                return;
            case 28:
                ((mv0) obj).a("");
                return;
            default:
                ((jp7) obj).c();
                return;
        }
    }
}
