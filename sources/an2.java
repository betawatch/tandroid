// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class an2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en2 b;

    public /* synthetic */ an2(en2 en2Var, byte b) {
        this.a = b;
        this.b = en2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c4 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        cn2 cn2Var;
        long j;
        cn2 cn2Var2;
        boolean z;
        long k;
        float f;
        cn2 cn2Var3;
        byte b = this.a;
        byte b2 = 10;
        um2 um2Var = null;
        en2 en2Var = this.b;
        switch (b) {
            case 0:
                if (!en2Var.i0 && !en2Var.r0) {
                    dn2 dn2Var = en2Var.n0;
                    if (dn2Var != null && (cn2Var = dn2Var.d) != null) {
                        cn2Var.setVolume(0.0f);
                    }
                    dn2 dn2Var2 = en2Var.k0;
                    en2Var.n0 = dn2Var2;
                    if (dn2Var2 != null && dn2Var2.n != null) {
                        Runnable runnable = en2Var.p0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        dn2 dn2Var3 = en2Var.n0;
                        cn2 cn2Var4 = dn2Var3.d;
                        if (cn2Var4 != null) {
                            cn2Var4.setVolume(dn2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(en2Var.getContext());
                        ImageView imageView = new ImageView(en2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, nqh.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(en2Var.getContext());
                        rh4.u(13.0f, 2131744155, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, nqh.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        g16 I = g16.I(en2Var.a, en2Var.b, en2Var);
                        if (en2Var.n0.n.K) {
                            hva hvaVar = new hva(en2Var.getContext(), 0);
                            hvaVar.b = 0.0f;
                            hvaVar.c = 1.5f;
                            hvaVar.c(en2Var.n0.n.P);
                            hvaVar.h = new mg2(en2Var, (byte) 25);
                            hvaVar.V = nm.M(220.0f);
                            I.q(hvaVar);
                            I.o(true);
                        }
                        I.k0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, ki6.M0(2131744264, null), new an2(en2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, ki6.M0(2131751521, null), new an2(en2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, nqh.o(yv7.w3, -2));
                        I.p = new sd((byte) 10);
                        I.i = (byte) 1;
                        I.m0 = true;
                        I.u = true;
                        I.v = false;
                        int M = nm.M(12.0f);
                        int M2 = nm.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new an2(en2Var, (byte) 6);
                        I.c0();
                        try {
                            en2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                en2Var.invalidate();
                break;
            case 2:
                if (en2Var.j0) {
                    en2Var.j0 = false;
                    en2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = en2Var.getPosition();
                dn2 mainPart = en2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    kgb kgbVar = mainPart.n;
                    j = kgbVar.X + ((long) (kgbVar.V * kgbVar.h0));
                }
                for (int i = 0; i < en2Var.h.size(); i++) {
                    dn2 dn2Var4 = (dn2) en2Var.h.get(i);
                    if (dn2Var4.n != null && (cn2Var2 = dn2Var4.d) != null) {
                        long duration = cn2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - dn2Var4.n.X, duration, 0L);
                        if (!en2Var.r0 || en2Var.u0) {
                            float f2 = k2;
                            kgb kgbVar2 = dn2Var4.n;
                            float f3 = duration;
                            if (f2 > kgbVar2.V * f3 && f2 < kgbVar2.W * f3) {
                                z = true;
                                kgb kgbVar3 = dn2Var4.n;
                                float f4 = duration;
                                k = Utilities.k(k2, (long) (kgbVar3.W * f4), (long) (kgbVar3.V * f4));
                                if (dn2Var4.d.isPlaying() != z) {
                                    cn2 cn2Var5 = dn2Var4.d;
                                    if (z) {
                                        cn2Var5.play();
                                    } else {
                                        cn2Var5.pause();
                                    }
                                }
                                cn2 cn2Var6 = dn2Var4.d;
                                if (!en2Var.z0) {
                                    kgb kgbVar4 = dn2Var4.n;
                                    if (!kgbVar4.Y && en2Var.r0) {
                                        f = kgbVar4.P;
                                        cn2Var6.setVolume(f);
                                        if (Math.abs((dn2Var4.g >= 0 ? dn2Var4.g : dn2Var4.d.getCurrentPosition()) - k) <= 450 && dn2Var4.g < 0) {
                                            cn2 cn2Var7 = dn2Var4.d;
                                            dn2Var4.g = k;
                                            cn2Var7.seekTo(k, en2Var.t0, new va2(dn2Var4, b2));
                                        }
                                    }
                                }
                                f = 0.0f;
                                cn2Var6.setVolume(f);
                                if (Math.abs((dn2Var4.g >= 0 ? dn2Var4.g : dn2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    cn2 cn2Var72 = dn2Var4.d;
                                    dn2Var4.g = k;
                                    cn2Var72.seekTo(k, en2Var.t0, new va2(dn2Var4, b2));
                                }
                            }
                        }
                        z = false;
                        kgb kgbVar32 = dn2Var4.n;
                        float f42 = duration;
                        k = Utilities.k(k2, (long) (kgbVar32.W * f42), (long) (kgbVar32.V * f42));
                        if (dn2Var4.d.isPlaying() != z) {
                        }
                        cn2 cn2Var62 = dn2Var4.d;
                        if (!en2Var.z0) {
                        }
                        f = 0.0f;
                        cn2Var62.setVolume(f);
                        if (Math.abs((dn2Var4.g >= 0 ? dn2Var4.g : dn2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                }
                qne qneVar = en2Var.v0;
                if (qneVar != null) {
                    qneVar.setProgress(position);
                }
                av8 av8Var = en2Var.w0;
                if (av8Var != null) {
                    av8Var.w(true);
                    en2Var.w0.y(true);
                }
                if (en2Var.r0 && en2Var.u0) {
                    nm.i3(en2Var.A0, (long) (1000.0f / nm.r));
                    break;
                }
                break;
            case 4:
                dn2 dn2Var5 = en2Var.n0;
                if (dn2Var5 != null) {
                    dn2Var5.a(null);
                    en2Var.q();
                    en2Var.invalidate();
                    Runnable runnable2 = en2Var.q0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                dn2 dn2Var6 = en2Var.n0;
                if (dn2Var6 != null && en2Var.h.indexOf(dn2Var6) >= 0) {
                    um2 um2Var2 = en2Var.f;
                    int indexOf = um2Var2.e.indexOf(dn2Var6.h);
                    ArrayList arrayList = um2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            tm2 tm2Var = (tm2) arrayList2.get(i3);
                            if (tm2Var.c != i2) {
                                sb.append("/");
                                i2 = tm2Var.c;
                            }
                            sb.append(".");
                        }
                        um2Var = new um2(sb.toString());
                    }
                    if (um2Var.e.size() <= 1) {
                        en2Var.b();
                        en2Var.invalidate();
                    }
                    en2Var.o(um2Var);
                    en2Var.j0 = true;
                    en2Var.q();
                    en2Var.invalidate();
                    Runnable runnable3 = en2Var.q0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    xjb xjbVar = ((ljb) en2Var).B0;
                    xjbVar.M0.a(false, true);
                    int size = um2Var.e.size();
                    zm2 zm2Var = xjbVar.K0;
                    if (size > 1) {
                        xjbVar.D0 = um2Var;
                        zm2Var.a(new vm2(um2Var, false), true);
                        xjbVar.K0.b(true, true);
                    } else {
                        zm2Var.b(false, true);
                    }
                    xjbVar.m0(true);
                    jz4 jz4Var = xjbVar.Q0;
                    if (jz4Var != null) {
                        jz4Var.setMultipleOnClick(xjbVar.E0.i());
                        xjbVar.Q0.setMaxCount(Math.min(10, um2.b() - xjbVar.E0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                dn2 dn2Var7 = en2Var.n0;
                if (dn2Var7 != null && (cn2Var3 = dn2Var7.d) != null) {
                    cn2Var3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
