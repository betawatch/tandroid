// default package

import android.content.Context;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ av6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        int i;
        xxa xxaVar;
        String d;
        TelephonyManager telephonyManager;
        byte b = this.a;
        byte b2 = 2;
        Integer num = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                zu6 zu6Var = (zu6) obj;
                try {
                    bv6 bv6Var = new bv6();
                    bv6Var.b = zu6Var;
                    Thread thread = new Thread(bv6Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 1:
                ((l41) obj).f();
                return;
            case 2:
                we7 we7Var = (we7) obj;
                if (we7Var != null) {
                    we7Var.a(null);
                    return;
                }
                return;
            case 3:
                yv7.e().k(yv7.Y4, 0, (TLRPC.Document) obj, 7);
                return;
            case 4:
                ((n07) obj).n = -1;
                return;
            case 5:
                j77 j77Var = (j77) obj;
                j77Var.f();
                j77Var.e(true);
                return;
            case 6:
                final f87 f87Var = (f87) obj;
                boolean z = f87Var.N;
                boolean z2 = !z;
                o38 o38Var = f87Var.e;
                e87 e87Var = f87Var.b;
                if (e87Var == null || o38Var == null) {
                    f87Var.T = 0;
                    return;
                }
                if (f87Var.Q && (xxaVar = f87Var.P) != null && xxaVar.f && !z) {
                    f87Var.T = 0;
                    return;
                }
                boolean g = f87Var.g();
                if (z) {
                    int computeVerticalScrollRange = e87Var.computeVerticalScrollRange();
                    f = (computeVerticalScrollRange - o38Var.h) + f87Var.s;
                    if (computeVerticalScrollRange <= 0 && f87Var.f.K() > 0 && (i = f87Var.T) < 3) {
                        f87Var.T = i + 1;
                        f87Var.o(true);
                        return;
                    }
                } else {
                    f = (-f87Var.s) - nm.M(6.0f);
                }
                f87Var.T = 0;
                float f2 = f87Var.w;
                float max = g ? -Math.max(0.0f, f2 - f) : Math.max(0.0f, f2 - f) + (-f2);
                if (!z && !g) {
                    max += e87Var.computeVerticalScrollOffset();
                }
                final float f3 = max;
                xxa xxaVar2 = f87Var.P;
                if (xxaVar2 != null) {
                    xxaVar2.d();
                }
                f87Var.Q = z2;
                final float translationY = e87Var.getTranslationY();
                final float f4 = f87Var.R;
                final float f5 = z ? 0.0f : 1.0f;
                if (translationY == f3) {
                    f87Var.P = null;
                    num = Integer.valueOf(z ? 0 : 8);
                    if (f87Var.S && !z) {
                        f87Var.S = false;
                        e87Var.setLayoutManager(f87Var.getNeededLayoutManager());
                        f87Var.N = true;
                        f87Var.o(true);
                    }
                } else {
                    xxa xxaVar3 = new xxa(new op4(translationY));
                    yxa yxaVar = new yxa(f3);
                    yxaVar.a(1.0f);
                    yxaVar.b(550.0f);
                    xxaVar3.m = yxaVar;
                    f87Var.P = xxaVar3;
                    xxaVar3.b(new fw3() { // from class: y77
                        @Override // fw3
                        public final void a(xxa xxaVar4, float f6, float f7) {
                            f87 f87Var2 = f87.this;
                            f87Var2.b.setTranslationY(f6);
                            f87Var2.i();
                            float f8 = translationY;
                            f87Var2.R = nm.V1(f4, f5, (f6 - f8) / (f3 - f8));
                        }
                    });
                    if (!z) {
                        f87Var.P.a(new b56(f87Var, z2, b2));
                    }
                    f87Var.P.a(new z77());
                    f87Var.P.h();
                }
                if (num == null || f87Var.getVisibility() == num.intValue()) {
                    return;
                }
                f87Var.setVisibility(num.intValue());
                return;
            case 7:
                ((z97) obj).setVisibility(8);
                return;
            case 8:
                q58 q58Var = (q58) obj;
                q58Var.C0 = true;
                q58Var.s();
                return;
            case 9:
                ((qb7) ((ea7) obj).T).n.f();
                return;
            case 10:
                ((yb7) obj).a();
                return;
            case 11:
                nm.J3(((gd7) obj).o1);
                return;
            case 12:
                ((qo1) obj).run();
                return;
            case 13:
                rdb rdbVar = ((kj7) obj).H;
                if (rdbVar != null) {
                    rdbVar.p(3, true);
                    return;
                }
                return;
            case 14:
                ((mg2) obj).a(null);
                return;
            case 15:
                ((yn7) obj).invalidateSelf();
                return;
            case 16:
                try {
                    ((xp7) obj).c.s(ncg.p());
                    return;
                } catch (Exception e2) {
                    cdg.e("MultiInputVG", "Error releasing GlObjectsProvider", e2);
                    return;
                }
            case 17:
                xp7 xp7Var = (xp7) ((mk4) obj).a;
                xp7Var.d.a(xp7Var.s);
                return;
            case 18:
                tib tibVar = (tib) obj;
                if (tibVar.M) {
                    tibVar.M = false;
                    tibVar.invalidate();
                    return;
                }
                return;
            case 19:
                ((MusicPlayerService) obj).stopSelf();
                return;
            case 20:
                ((lq7) obj).invalidateSelf();
                return;
            case 21:
                es7 es7Var = (es7) obj;
                sc3 sc3Var = (sc3) es7Var.a.get();
                if (sc3Var != null) {
                    int h = es7Var.c.h();
                    tc3 tc3Var = sc3Var.a;
                    synchronized (tc3Var) {
                        int i2 = tc3Var.n;
                        if (i2 == 0 || tc3Var.e) {
                            if (i2 != h || tc3Var.o == null) {
                                tc3Var.n = h;
                                if (h == 1 || h == 0 || h == 8) {
                                    return;
                                }
                                if (tc3Var.o == null) {
                                    Context context = tc3Var.a;
                                    String str = t7f.a;
                                    if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                        String networkCountryIso = telephonyManager.getNetworkCountryIso();
                                        if (!TextUtils.isEmpty(networkCountryIso)) {
                                            d = iqg.d(networkCountryIso);
                                            tc3Var.o = d;
                                        }
                                    }
                                    d = iqg.d(Locale.getDefault().getCountry());
                                    tc3Var.o = d;
                                }
                                tc3Var.l = tc3Var.c(h);
                                tc3Var.d.getClass();
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                tc3Var.e(tc3Var.i, tc3Var.g > 0 ? (int) (elapsedRealtime - tc3Var.h) : 0, tc3Var.l);
                                tc3Var.h = elapsedRealtime;
                                tc3Var.i = 0L;
                                tc3Var.k = 0L;
                                tc3Var.j = 0L;
                                jva jvaVar = tc3Var.f;
                                jvaVar.a.clear();
                                jvaVar.c = -1;
                                jvaVar.d = 0;
                                jvaVar.e = 0;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 22:
                nm.J3(((ls7) ((mk4) obj).a).I1);
                return;
            case 23:
                ((qt7) obj).requestLayout();
                return;
            case 24:
                ((ViewGroup) obj).setVisibility(8);
                return;
            case 25:
                ((ot7) obj).l.setVisibility(4);
                return;
            case 26:
                ((mm3) obj).jumpDrawablesToCurrentState();
                return;
            case 27:
                yt7 yt7Var = (yt7) obj;
                yt7Var.y = null;
                yt7Var.n0(true);
                return;
            case 28:
                ((bg7) obj).a(Boolean.FALSE);
                return;
            default:
                ((kd6) obj).setLoading(null);
                return;
        }
    }
}
