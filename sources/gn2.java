// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class gn2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kn2 b;

    public /* synthetic */ gn2(kn2 kn2Var, byte b) {
        this.a = b;
        this.b = kn2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c6 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        in2 in2Var;
        long j;
        in2 in2Var2;
        boolean z;
        boolean z2;
        long k;
        float f;
        in2 in2Var3;
        byte b = this.a;
        an2 an2Var = null;
        boolean z3 = true;
        kn2 kn2Var = this.b;
        switch (b) {
            case 0:
                if (!kn2Var.f0 && !kn2Var.o0) {
                    jn2 jn2Var = kn2Var.k0;
                    if (jn2Var != null && (in2Var = jn2Var.d) != null) {
                        in2Var.setVolume(0.0f);
                    }
                    jn2 jn2Var2 = kn2Var.h0;
                    kn2Var.k0 = jn2Var2;
                    if (jn2Var2 != null && jn2Var2.n != null) {
                        Runnable runnable = kn2Var.m0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        jn2 jn2Var3 = kn2Var.k0;
                        in2 in2Var4 = jn2Var3.d;
                        if (in2Var4 != null) {
                            in2Var4.setVolume(jn2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(kn2Var.getContext());
                        ImageView imageView = new ImageView(kn2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, b1f.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(kn2Var.getContext());
                        ah4.u(13.0f, 2131744278, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, b1f.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        uz5 I = uz5.I(kn2Var.a, kn2Var.b, kn2Var);
                        if (kn2Var.k0.n.K) {
                            jva jvaVar = new jva(kn2Var.getContext(), 0);
                            jvaVar.b = 0.0f;
                            jvaVar.c = 1.5f;
                            jvaVar.c(kn2Var.k0.n.P);
                            jvaVar.h = new rg2(kn2Var, (byte) 25);
                            jvaVar.S = am.M(220.0f);
                            I.q(jvaVar);
                            I.o(true);
                        }
                        I.k0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, jh6.M0(2131744387, null), new gn2(kn2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, jh6.M0(2131751557, null), new gn2(kn2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, b1f.o(ru7.w3, -2));
                        I.p = new uc((byte) 10);
                        I.i = (byte) 1;
                        I.m0 = true;
                        I.u = true;
                        I.v = false;
                        int M = am.M(12.0f);
                        int M2 = am.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new gn2(kn2Var, (byte) 6);
                        I.c0();
                        try {
                            kn2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                kn2Var.invalidate();
                break;
            case 2:
                if (kn2Var.g0) {
                    kn2Var.g0 = false;
                    kn2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = kn2Var.getPosition();
                jn2 mainPart = kn2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    kgb kgbVar = mainPart.n;
                    j = kgbVar.X + ((long) (kgbVar.V * kgbVar.h0));
                }
                int i = 0;
                while (i < kn2Var.h.size()) {
                    jn2 jn2Var4 = (jn2) kn2Var.h.get(i);
                    if (jn2Var4.n != null && (in2Var2 = jn2Var4.d) != null) {
                        long duration = in2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - jn2Var4.n.X, duration, 0L);
                        if (!kn2Var.o0 || kn2Var.r0) {
                            float f2 = k2;
                            kgb kgbVar2 = jn2Var4.n;
                            float f3 = duration;
                            if (f2 > kgbVar2.V * f3 && f2 < kgbVar2.W * f3) {
                                z = z3;
                                kgb kgbVar3 = jn2Var4.n;
                                float f4 = duration;
                                z2 = z;
                                k = Utilities.k(k2, (long) (kgbVar3.W * f4), (long) (kgbVar3.V * f4));
                                if (jn2Var4.d.isPlaying() != z2) {
                                    in2 in2Var5 = jn2Var4.d;
                                    if (z2) {
                                        in2Var5.play();
                                    } else {
                                        in2Var5.pause();
                                    }
                                }
                                in2 in2Var6 = jn2Var4.d;
                                if (!kn2Var.w0) {
                                    kgb kgbVar4 = jn2Var4.n;
                                    if (!kgbVar4.Y && kn2Var.o0) {
                                        f = kgbVar4.P;
                                        in2Var6.setVolume(f);
                                        if (Math.abs((jn2Var4.g >= 0 ? jn2Var4.g : jn2Var4.d.getCurrentPosition()) - k) <= 450 && jn2Var4.g < 0) {
                                            in2 in2Var7 = jn2Var4.d;
                                            jn2Var4.g = k;
                                            in2Var7.seekTo(k, kn2Var.q0, new je2(jn2Var4, (byte) 8));
                                        }
                                    }
                                }
                                f = 0.0f;
                                in2Var6.setVolume(f);
                                if (Math.abs((jn2Var4.g >= 0 ? jn2Var4.g : jn2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    in2 in2Var72 = jn2Var4.d;
                                    jn2Var4.g = k;
                                    in2Var72.seekTo(k, kn2Var.q0, new je2(jn2Var4, (byte) 8));
                                }
                            }
                        }
                        z = false;
                        kgb kgbVar32 = jn2Var4.n;
                        float f42 = duration;
                        z2 = z;
                        k = Utilities.k(k2, (long) (kgbVar32.W * f42), (long) (kgbVar32.V * f42));
                        if (jn2Var4.d.isPlaying() != z2) {
                        }
                        in2 in2Var62 = jn2Var4.d;
                        if (!kn2Var.w0) {
                        }
                        f = 0.0f;
                        in2Var62.setVolume(f);
                        if (Math.abs((jn2Var4.g >= 0 ? jn2Var4.g : jn2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                    i++;
                    z3 = true;
                }
                t0c t0cVar = kn2Var.s0;
                if (t0cVar != null) {
                    t0cVar.setProgress(position);
                }
                gu8 gu8Var = kn2Var.t0;
                if (gu8Var != null) {
                    gu8Var.w(true);
                    kn2Var.t0.y(true);
                }
                if (kn2Var.o0 && kn2Var.r0) {
                    am.g3(kn2Var.x0, (long) (1000.0f / am.r));
                    break;
                }
                break;
            case 4:
                jn2 jn2Var5 = kn2Var.k0;
                if (jn2Var5 != null) {
                    jn2Var5.a(null);
                    kn2Var.q();
                    kn2Var.invalidate();
                    Runnable runnable2 = kn2Var.n0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                jn2 jn2Var6 = kn2Var.k0;
                if (jn2Var6 != null && kn2Var.h.indexOf(jn2Var6) >= 0) {
                    an2 an2Var2 = kn2Var.f;
                    int indexOf = an2Var2.e.indexOf(jn2Var6.h);
                    ArrayList arrayList = an2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            zm2 zm2Var = (zm2) arrayList2.get(i3);
                            if (zm2Var.c != i2) {
                                sb.append("/");
                                i2 = zm2Var.c;
                            }
                            sb.append(".");
                        }
                        an2Var = new an2(sb.toString());
                    }
                    if (an2Var.e.size() <= 1) {
                        kn2Var.b();
                        kn2Var.invalidate();
                    }
                    kn2Var.o(an2Var);
                    kn2Var.g0 = true;
                    kn2Var.q();
                    kn2Var.invalidate();
                    Runnable runnable3 = kn2Var.n0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    bkb bkbVar = ((pjb) kn2Var).y0;
                    bkbVar.J0.a(false, true);
                    int size = an2Var.e.size();
                    fn2 fn2Var = bkbVar.H0;
                    if (size > 1) {
                        bkbVar.A0 = an2Var;
                        fn2Var.a(new bn2(an2Var, false), true);
                        bkbVar.H0.b(true, true);
                    } else {
                        fn2Var.b(false, true);
                    }
                    bkbVar.m0(true);
                    rx4 rx4Var = bkbVar.N0;
                    if (rx4Var != null) {
                        rx4Var.setMultipleOnClick(bkbVar.B0.i());
                        bkbVar.N0.setMaxCount(Math.min(10, an2.b() - bkbVar.B0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                jn2 jn2Var7 = kn2Var.k0;
                if (jn2Var7 != null && (in2Var3 = jn2Var7.d) != null) {
                    in2Var3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
