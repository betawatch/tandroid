// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class op2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp2 b;

    public /* synthetic */ op2(sp2 sp2Var, byte b) {
        this.a = b;
        this.b = sp2Var;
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
        qp2 qp2Var;
        long j;
        qp2 qp2Var2;
        boolean z;
        long k;
        float f;
        qp2 qp2Var3;
        byte b = this.a;
        byte b2 = 10;
        ip2 ip2Var = null;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                if (!sp2Var.i0 && !sp2Var.r0) {
                    rp2 rp2Var = sp2Var.n0;
                    if (rp2Var != null && (qp2Var = rp2Var.d) != null) {
                        qp2Var.setVolume(0.0f);
                    }
                    rp2 rp2Var2 = sp2Var.k0;
                    sp2Var.n0 = rp2Var2;
                    if (rp2Var2 != null && rp2Var2.n != null) {
                        Runnable runnable = sp2Var.p0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        rp2 rp2Var3 = sp2Var.n0;
                        qp2 qp2Var4 = rp2Var3.d;
                        if (qp2Var4 != null) {
                            qp2Var4.setVolume(rp2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(sp2Var.getContext());
                        ImageView imageView = new ImageView(sp2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, hyg.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(sp2Var.getContext());
                        jl4.u(13.0f, 2131744155, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, hyg.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        w66 I = w66.I(sp2Var.a, sp2Var.b, sp2Var);
                        if (sp2Var.n0.n.K) {
                            k5b k5bVar = new k5b(sp2Var.getContext(), 0);
                            k5bVar.b = 0.0f;
                            k5bVar.c = 1.5f;
                            k5bVar.c(sp2Var.n0.n.P);
                            k5bVar.h = new xi2(sp2Var, (byte) 25);
                            k5bVar.V = an.M(220.0f);
                            I.q(k5bVar);
                            I.o(true);
                        }
                        I.k0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, oo6.M0(2131744264, null), new op2(sp2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, oo6.M0(2131751521, null), new op2(sp2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, hyg.o(q28.w3, -2));
                        I.p = new wd((byte) 10);
                        I.i = (byte) 1;
                        I.m0 = true;
                        I.u = true;
                        I.v = false;
                        int M = an.M(12.0f);
                        int M2 = an.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new op2(sp2Var, (byte) 6);
                        I.c0();
                        try {
                            sp2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                sp2Var.invalidate();
                break;
            case 2:
                if (sp2Var.j0) {
                    sp2Var.j0 = false;
                    sp2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = sp2Var.getPosition();
                rp2 mainPart = sp2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    vqb vqbVar = mainPart.n;
                    j = vqbVar.X + ((long) (vqbVar.V * vqbVar.h0));
                }
                for (int i = 0; i < sp2Var.h.size(); i++) {
                    rp2 rp2Var4 = (rp2) sp2Var.h.get(i);
                    if (rp2Var4.n != null && (qp2Var2 = rp2Var4.d) != null) {
                        long duration = qp2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - rp2Var4.n.X, duration, 0L);
                        if (!sp2Var.r0 || sp2Var.u0) {
                            float f2 = k2;
                            vqb vqbVar2 = rp2Var4.n;
                            float f3 = duration;
                            if (f2 > vqbVar2.V * f3 && f2 < vqbVar2.W * f3) {
                                z = true;
                                vqb vqbVar3 = rp2Var4.n;
                                float f4 = duration;
                                k = Utilities.k(k2, (long) (vqbVar3.W * f4), (long) (vqbVar3.V * f4));
                                if (rp2Var4.d.isPlaying() != z) {
                                    qp2 qp2Var5 = rp2Var4.d;
                                    if (z) {
                                        qp2Var5.play();
                                    } else {
                                        qp2Var5.pause();
                                    }
                                }
                                qp2 qp2Var6 = rp2Var4.d;
                                if (!sp2Var.z0) {
                                    vqb vqbVar4 = rp2Var4.n;
                                    if (!vqbVar4.Y && sp2Var.r0) {
                                        f = vqbVar4.P;
                                        qp2Var6.setVolume(f);
                                        if (Math.abs((rp2Var4.g >= 0 ? rp2Var4.g : rp2Var4.d.getCurrentPosition()) - k) <= 450 && rp2Var4.g < 0) {
                                            qp2 qp2Var7 = rp2Var4.d;
                                            rp2Var4.g = k;
                                            qp2Var7.seekTo(k, sp2Var.t0, new wc2(rp2Var4, b2));
                                        }
                                    }
                                }
                                f = 0.0f;
                                qp2Var6.setVolume(f);
                                if (Math.abs((rp2Var4.g >= 0 ? rp2Var4.g : rp2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    qp2 qp2Var72 = rp2Var4.d;
                                    rp2Var4.g = k;
                                    qp2Var72.seekTo(k, sp2Var.t0, new wc2(rp2Var4, b2));
                                }
                            }
                        }
                        z = false;
                        vqb vqbVar32 = rp2Var4.n;
                        float f42 = duration;
                        k = Utilities.k(k2, (long) (vqbVar32.W * f42), (long) (vqbVar32.V * f42));
                        if (rp2Var4.d.isPlaying() != z) {
                        }
                        qp2 qp2Var62 = rp2Var4.d;
                        if (!sp2Var.z0) {
                        }
                        f = 0.0f;
                        qp2Var62.setVolume(f);
                        if (Math.abs((rp2Var4.g >= 0 ? rp2Var4.g : rp2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                }
                bvd bvdVar = sp2Var.v0;
                if (bvdVar != null) {
                    bvdVar.setProgress(position);
                }
                n29 n29Var = sp2Var.w0;
                if (n29Var != null) {
                    n29Var.w(true);
                    sp2Var.w0.y(true);
                }
                if (sp2Var.r0 && sp2Var.u0) {
                    an.i3(sp2Var.A0, (long) (1000.0f / an.r));
                    break;
                }
                break;
            case 4:
                rp2 rp2Var5 = sp2Var.n0;
                if (rp2Var5 != null) {
                    rp2Var5.a(null);
                    sp2Var.q();
                    sp2Var.invalidate();
                    Runnable runnable2 = sp2Var.q0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                rp2 rp2Var6 = sp2Var.n0;
                if (rp2Var6 != null && sp2Var.h.indexOf(rp2Var6) >= 0) {
                    ip2 ip2Var2 = sp2Var.f;
                    int indexOf = ip2Var2.e.indexOf(rp2Var6.h);
                    ArrayList arrayList = ip2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            hp2 hp2Var = (hp2) arrayList2.get(i3);
                            if (hp2Var.c != i2) {
                                sb.append("/");
                                i2 = hp2Var.c;
                            }
                            sb.append(".");
                        }
                        ip2Var = new ip2(sb.toString());
                    }
                    if (ip2Var.e.size() <= 1) {
                        sp2Var.b();
                        sp2Var.invalidate();
                    }
                    sp2Var.o(ip2Var);
                    sp2Var.j0 = true;
                    sp2Var.q();
                    sp2Var.invalidate();
                    Runnable runnable3 = sp2Var.q0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    nub nubVar = ((bub) sp2Var).B0;
                    nubVar.M0.a(false, true);
                    int size = ip2Var.e.size();
                    np2 np2Var = nubVar.K0;
                    if (size > 1) {
                        nubVar.D0 = ip2Var;
                        np2Var.a(new jp2(ip2Var, false), true);
                        nubVar.K0.b(true, true);
                    } else {
                        np2Var.b(false, true);
                    }
                    nubVar.m0(true);
                    j35 j35Var = nubVar.Q0;
                    if (j35Var != null) {
                        j35Var.setMultipleOnClick(nubVar.E0.i());
                        nubVar.Q0.setMaxCount(Math.min(10, ip2.b() - nubVar.E0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                rp2 rp2Var7 = sp2Var.n0;
                if (rp2Var7 != null && (qp2Var3 = rp2Var7.d) != null) {
                    qp2Var3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
