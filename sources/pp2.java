// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pp2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp2 b;

    public /* synthetic */ pp2(tp2 tp2Var, byte b) {
        this.a = b;
        this.b = tp2Var;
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
        rp2 rp2Var;
        long j;
        rp2 rp2Var2;
        boolean z;
        long k;
        float f;
        rp2 rp2Var3;
        byte b = this.a;
        byte b2 = 10;
        jp2 jp2Var = null;
        tp2 tp2Var = this.b;
        switch (b) {
            case 0:
                if (!tp2Var.i0 && !tp2Var.r0) {
                    sp2 sp2Var = tp2Var.n0;
                    if (sp2Var != null && (rp2Var = sp2Var.d) != null) {
                        rp2Var.setVolume(0.0f);
                    }
                    sp2 sp2Var2 = tp2Var.k0;
                    tp2Var.n0 = sp2Var2;
                    if (sp2Var2 != null && sp2Var2.n != null) {
                        Runnable runnable = tp2Var.p0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        sp2 sp2Var3 = tp2Var.n0;
                        rp2 rp2Var4 = sp2Var3.d;
                        if (rp2Var4 != null) {
                            rp2Var4.setVolume(sp2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(tp2Var.getContext());
                        ImageView imageView = new ImageView(tp2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, tzg.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(tp2Var.getContext());
                        kl4.u(13.0f, 2131744155, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, tzg.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        y66 I = y66.I(tp2Var.a, tp2Var.b, tp2Var);
                        if (tp2Var.n0.n.K) {
                            j6b j6bVar = new j6b(tp2Var.getContext(), 0);
                            j6bVar.b = 0.0f;
                            j6bVar.c = 1.5f;
                            j6bVar.c(tp2Var.n0.n.P);
                            j6bVar.h = new yi2(tp2Var, (byte) 25);
                            j6bVar.V = an.M(220.0f);
                            I.q(j6bVar);
                            I.o(true);
                        }
                        I.k0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, qo6.M0(2131744264, null), new pp2(tp2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, qo6.M0(2131751521, null), new pp2(tp2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, tzg.o(e38.w3, -2));
                        I.p = new wd((byte) 10);
                        I.i = (byte) 1;
                        I.m0 = true;
                        I.u = true;
                        I.v = false;
                        int M = an.M(12.0f);
                        int M2 = an.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new pp2(tp2Var, (byte) 6);
                        I.c0();
                        try {
                            tp2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                tp2Var.invalidate();
                break;
            case 2:
                if (tp2Var.j0) {
                    tp2Var.j0 = false;
                    tp2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = tp2Var.getPosition();
                sp2 mainPart = tp2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    urb urbVar = mainPart.n;
                    j = urbVar.X + ((long) (urbVar.V * urbVar.h0));
                }
                for (int i = 0; i < tp2Var.h.size(); i++) {
                    sp2 sp2Var4 = (sp2) tp2Var.h.get(i);
                    if (sp2Var4.n != null && (rp2Var2 = sp2Var4.d) != null) {
                        long duration = rp2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - sp2Var4.n.X, duration, 0L);
                        if (!tp2Var.r0 || tp2Var.u0) {
                            float f2 = k2;
                            urb urbVar2 = sp2Var4.n;
                            float f3 = duration;
                            if (f2 > urbVar2.V * f3 && f2 < urbVar2.W * f3) {
                                z = true;
                                urb urbVar3 = sp2Var4.n;
                                float f4 = duration;
                                k = Utilities.k(k2, (long) (urbVar3.W * f4), (long) (urbVar3.V * f4));
                                if (sp2Var4.d.isPlaying() != z) {
                                    rp2 rp2Var5 = sp2Var4.d;
                                    if (z) {
                                        rp2Var5.play();
                                    } else {
                                        rp2Var5.pause();
                                    }
                                }
                                rp2 rp2Var6 = sp2Var4.d;
                                if (!tp2Var.z0) {
                                    urb urbVar4 = sp2Var4.n;
                                    if (!urbVar4.Y && tp2Var.r0) {
                                        f = urbVar4.P;
                                        rp2Var6.setVolume(f);
                                        if (Math.abs((sp2Var4.g >= 0 ? sp2Var4.g : sp2Var4.d.getCurrentPosition()) - k) <= 450 && sp2Var4.g < 0) {
                                            rp2 rp2Var7 = sp2Var4.d;
                                            sp2Var4.g = k;
                                            rp2Var7.seekTo(k, tp2Var.t0, new xc2(sp2Var4, b2));
                                        }
                                    }
                                }
                                f = 0.0f;
                                rp2Var6.setVolume(f);
                                if (Math.abs((sp2Var4.g >= 0 ? sp2Var4.g : sp2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    rp2 rp2Var72 = sp2Var4.d;
                                    sp2Var4.g = k;
                                    rp2Var72.seekTo(k, tp2Var.t0, new xc2(sp2Var4, b2));
                                }
                            }
                        }
                        z = false;
                        urb urbVar32 = sp2Var4.n;
                        float f42 = duration;
                        k = Utilities.k(k2, (long) (urbVar32.W * f42), (long) (urbVar32.V * f42));
                        if (sp2Var4.d.isPlaying() != z) {
                        }
                        rp2 rp2Var62 = sp2Var4.d;
                        if (!tp2Var.z0) {
                        }
                        f = 0.0f;
                        rp2Var62.setVolume(f);
                        if (Math.abs((sp2Var4.g >= 0 ? sp2Var4.g : sp2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                }
                owd owdVar = tp2Var.v0;
                if (owdVar != null) {
                    owdVar.setProgress(position);
                }
                n39 n39Var = tp2Var.w0;
                if (n39Var != null) {
                    n39Var.w(true);
                    tp2Var.w0.y(true);
                }
                if (tp2Var.r0 && tp2Var.u0) {
                    an.i3(tp2Var.A0, (long) (1000.0f / an.r));
                    break;
                }
                break;
            case 4:
                sp2 sp2Var5 = tp2Var.n0;
                if (sp2Var5 != null) {
                    sp2Var5.a(null);
                    tp2Var.q();
                    tp2Var.invalidate();
                    Runnable runnable2 = tp2Var.q0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                sp2 sp2Var6 = tp2Var.n0;
                if (sp2Var6 != null && tp2Var.h.indexOf(sp2Var6) >= 0) {
                    jp2 jp2Var2 = tp2Var.f;
                    int indexOf = jp2Var2.e.indexOf(sp2Var6.h);
                    ArrayList arrayList = jp2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            ip2 ip2Var = (ip2) arrayList2.get(i3);
                            if (ip2Var.c != i2) {
                                sb.append("/");
                                i2 = ip2Var.c;
                            }
                            sb.append(".");
                        }
                        jp2Var = new jp2(sb.toString());
                    }
                    if (jp2Var.e.size() <= 1) {
                        tp2Var.b();
                        tp2Var.invalidate();
                    }
                    tp2Var.o(jp2Var);
                    tp2Var.j0 = true;
                    tp2Var.q();
                    tp2Var.invalidate();
                    Runnable runnable3 = tp2Var.q0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    lvb lvbVar = ((avb) tp2Var).B0;
                    lvbVar.M0.a(false, true);
                    int size = jp2Var.e.size();
                    op2 op2Var = lvbVar.K0;
                    if (size > 1) {
                        lvbVar.D0 = jp2Var;
                        op2Var.a(new kp2(jp2Var, false), true);
                        lvbVar.K0.b(true, true);
                    } else {
                        op2Var.b(false, true);
                    }
                    lvbVar.m0(true);
                    k35 k35Var = lvbVar.Q0;
                    if (k35Var != null) {
                        k35Var.setMultipleOnClick(lvbVar.E0.i());
                        lvbVar.Q0.setMaxCount(Math.min(10, jp2.b() - lvbVar.E0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                sp2 sp2Var7 = tp2Var.n0;
                if (sp2Var7 != null && (rp2Var3 = sp2Var7.d) != null) {
                    rp2Var3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
