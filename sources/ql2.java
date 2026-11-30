// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ql2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul2 b;

    public /* synthetic */ ql2(ul2 ul2Var, byte b) {
        this.a = b;
        this.b = ul2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c5 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a0  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        sl2 sl2Var;
        long j;
        sl2 sl2Var2;
        boolean z;
        long k;
        float f;
        sl2 sl2Var3;
        byte b = this.a;
        byte b2 = 6;
        kl2 kl2Var = null;
        ul2 ul2Var = this.b;
        switch (b) {
            case 0:
                if (!ul2Var.f0 && !ul2Var.o0) {
                    tl2 tl2Var = ul2Var.k0;
                    if (tl2Var != null && (sl2Var = tl2Var.d) != null) {
                        sl2Var.setVolume(0.0f);
                    }
                    tl2 tl2Var2 = ul2Var.h0;
                    ul2Var.k0 = tl2Var2;
                    if (tl2Var2 != null && tl2Var2.n != null) {
                        Runnable runnable = ul2Var.m0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        tl2 tl2Var3 = ul2Var.k0;
                        sl2 sl2Var4 = tl2Var3.d;
                        if (sl2Var4 != null) {
                            sl2Var4.setVolume(tl2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(ul2Var.getContext());
                        ImageView imageView = new ImageView(ul2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, rwe.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(ul2Var.getContext());
                        se4.v(13.0f, 2131744351, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, rwe.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        jw5 I = jw5.I(ul2Var.a, ul2Var.b, ul2Var);
                        if (ul2Var.k0.n.K) {
                            zqa zqaVar = new zqa(ul2Var.getContext(), 0);
                            zqaVar.b = 0.0f;
                            zqaVar.c = 1.5f;
                            zqaVar.c(ul2Var.k0.n.P);
                            zqaVar.h = new df2(ul2Var, (byte) 25);
                            zqaVar.S = hl.M(220.0f);
                            I.q(zqaVar);
                            I.o(true);
                        }
                        I.e0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, xd6.M0(2131744460, null), new ql2(ul2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, xd6.M0(2131751555, null), new ql2(ul2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, rwe.o(lq7.w3, -2));
                        I.p = new kc((byte) 10);
                        I.i = (byte) 1;
                        I.g0 = true;
                        I.u = true;
                        I.v = false;
                        int M = hl.M(12.0f);
                        int M2 = hl.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new ql2(ul2Var, b2);
                        I.c0();
                        try {
                            ul2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                ul2Var.invalidate();
                break;
            case 2:
                if (ul2Var.g0) {
                    ul2Var.g0 = false;
                    ul2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = ul2Var.getPosition();
                tl2 mainPart = ul2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    zbb zbbVar = mainPart.n;
                    j = zbbVar.X + ((long) (zbbVar.V * zbbVar.h0));
                }
                for (int i = 0; i < ul2Var.h.size(); i++) {
                    tl2 tl2Var4 = (tl2) ul2Var.h.get(i);
                    if (tl2Var4.n != null && (sl2Var2 = tl2Var4.d) != null) {
                        long duration = sl2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - tl2Var4.n.X, duration, 0L);
                        if (!ul2Var.o0 || ul2Var.r0) {
                            float f2 = k2;
                            zbb zbbVar2 = tl2Var4.n;
                            float f3 = duration;
                            if (f2 > zbbVar2.V * f3 && f2 < zbbVar2.W * f3) {
                                z = true;
                                zbb zbbVar3 = tl2Var4.n;
                                float f4 = duration;
                                k = Utilities.k(k2, (long) (zbbVar3.W * f4), (long) (zbbVar3.V * f4));
                                if (tl2Var4.d.isPlaying() != z) {
                                    sl2 sl2Var5 = tl2Var4.d;
                                    if (z) {
                                        sl2Var5.play();
                                    } else {
                                        sl2Var5.pause();
                                    }
                                }
                                sl2 sl2Var6 = tl2Var4.d;
                                if (!ul2Var.w0) {
                                    zbb zbbVar4 = tl2Var4.n;
                                    if (!zbbVar4.Y && ul2Var.o0) {
                                        f = zbbVar4.P;
                                        sl2Var6.setVolume(f);
                                        if (Math.abs((tl2Var4.g >= 0 ? tl2Var4.g : tl2Var4.d.getCurrentPosition()) - k) <= 450 && tl2Var4.g < 0) {
                                            sl2 sl2Var7 = tl2Var4.d;
                                            tl2Var4.g = k;
                                            sl2Var7.seekTo(k, ul2Var.q0, new fe2(tl2Var4, (byte) 6));
                                        }
                                    }
                                }
                                f = 0.0f;
                                sl2Var6.setVolume(f);
                                if (Math.abs((tl2Var4.g >= 0 ? tl2Var4.g : tl2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    sl2 sl2Var72 = tl2Var4.d;
                                    tl2Var4.g = k;
                                    sl2Var72.seekTo(k, ul2Var.q0, new fe2(tl2Var4, (byte) 6));
                                }
                            }
                        }
                        z = false;
                        zbb zbbVar32 = tl2Var4.n;
                        float f42 = duration;
                        k = Utilities.k(k2, (long) (zbbVar32.W * f42), (long) (zbbVar32.V * f42));
                        if (tl2Var4.d.isPlaying() != z) {
                        }
                        sl2 sl2Var62 = tl2Var4.d;
                        if (!ul2Var.w0) {
                        }
                        f = 0.0f;
                        sl2Var62.setVolume(f);
                        if (Math.abs((tl2Var4.g >= 0 ? tl2Var4.g : tl2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                }
                hwb hwbVar = ul2Var.s0;
                if (hwbVar != null) {
                    hwbVar.setProgress(position);
                }
                zp8 zp8Var = ul2Var.t0;
                if (zp8Var != null) {
                    zp8Var.w(true);
                    ul2Var.t0.y(true);
                }
                if (ul2Var.o0 && ul2Var.r0) {
                    hl.e3(ul2Var.x0, (long) (1000.0f / hl.r));
                    break;
                }
                break;
            case 4:
                tl2 tl2Var5 = ul2Var.k0;
                if (tl2Var5 != null) {
                    tl2Var5.a(null);
                    ul2Var.q();
                    ul2Var.invalidate();
                    Runnable runnable2 = ul2Var.n0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                tl2 tl2Var6 = ul2Var.k0;
                if (tl2Var6 != null && ul2Var.h.indexOf(tl2Var6) >= 0) {
                    kl2 kl2Var2 = ul2Var.f;
                    int indexOf = kl2Var2.e.indexOf(tl2Var6.h);
                    ArrayList arrayList = kl2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            jl2 jl2Var = (jl2) arrayList2.get(i3);
                            if (jl2Var.c != i2) {
                                sb.append("/");
                                i2 = jl2Var.c;
                            }
                            sb.append(".");
                        }
                        kl2Var = new kl2(sb.toString());
                    }
                    if (kl2Var.e.size() <= 1) {
                        ul2Var.b();
                        ul2Var.invalidate();
                    }
                    ul2Var.o(kl2Var);
                    ul2Var.g0 = true;
                    ul2Var.q();
                    ul2Var.invalidate();
                    Runnable runnable3 = ul2Var.n0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    qfb qfbVar = ((efb) ul2Var).y0;
                    qfbVar.J0.a(false, true);
                    int size = kl2Var.e.size();
                    pl2 pl2Var = qfbVar.H0;
                    if (size > 1) {
                        qfbVar.A0 = kl2Var;
                        pl2Var.a(new ll2(kl2Var, false), true);
                        qfbVar.H0.b(true, true);
                    } else {
                        pl2Var.b(false, true);
                    }
                    qfbVar.m0(true);
                    jv4 jv4Var = qfbVar.N0;
                    if (jv4Var != null) {
                        jv4Var.setMultipleOnClick(qfbVar.B0.i());
                        qfbVar.N0.setMaxCount(Math.min(10, kl2.b() - qfbVar.B0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                tl2 tl2Var7 = ul2Var.k0;
                if (tl2Var7 != null && (sl2Var3 = tl2Var7.d) != null) {
                    sl2Var3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
