// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class bn2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn2 b;

    public /* synthetic */ bn2(fn2 fn2Var, byte b) {
        this.a = b;
        this.b = fn2Var;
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
        dn2 dn2Var;
        long j;
        dn2 dn2Var2;
        boolean z;
        long k;
        float f;
        dn2 dn2Var3;
        byte b = this.a;
        byte b2 = 10;
        vm2 vm2Var = null;
        fn2 fn2Var = this.b;
        switch (b) {
            case 0:
                if (!fn2Var.i0 && !fn2Var.r0) {
                    en2 en2Var = fn2Var.n0;
                    if (en2Var != null && (dn2Var = en2Var.d) != null) {
                        dn2Var.setVolume(0.0f);
                    }
                    en2 en2Var2 = fn2Var.k0;
                    fn2Var.n0 = en2Var2;
                    if (en2Var2 != null && en2Var2.n != null) {
                        Runnable runnable = fn2Var.p0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        en2 en2Var3 = fn2Var.n0;
                        dn2 dn2Var4 = en2Var3.d;
                        if (dn2Var4 != null) {
                            dn2Var4.setVolume(en2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(fn2Var.getContext());
                        ImageView imageView = new ImageView(fn2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, euh.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(fn2Var.getContext());
                        sh4.u(13.0f, 2131744121, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, euh.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        h16 I = h16.I(fn2Var.a, fn2Var.b, fn2Var);
                        if (fn2Var.n0.n.K) {
                            cxa cxaVar = new cxa(fn2Var.getContext(), 0);
                            cxaVar.b = 0.0f;
                            cxaVar.c = 1.5f;
                            cxaVar.c(fn2Var.n0.n.P);
                            cxaVar.h = new ng2(fn2Var, (byte) 25);
                            cxaVar.V = nm.M(220.0f);
                            I.q(cxaVar);
                            I.o(true);
                        }
                        I.k0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, fj6.M0(2131744231, null), new bn2(fn2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, fj6.M0(2131751521, null), new bn2(fn2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, euh.o(ex7.w3, -2));
                        I.p = new sd((byte) 10);
                        I.i = (byte) 1;
                        I.m0 = true;
                        I.u = true;
                        I.v = false;
                        int M = nm.M(12.0f);
                        int M2 = nm.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new bn2(fn2Var, (byte) 6);
                        I.c0();
                        try {
                            fn2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                fn2Var.invalidate();
                break;
            case 2:
                if (fn2Var.j0) {
                    fn2Var.j0 = false;
                    fn2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = fn2Var.getPosition();
                en2 mainPart = fn2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    fib fibVar = mainPart.n;
                    j = fibVar.X + ((long) (fibVar.V * fibVar.h0));
                }
                for (int i = 0; i < fn2Var.h.size(); i++) {
                    en2 en2Var4 = (en2) fn2Var.h.get(i);
                    if (en2Var4.n != null && (dn2Var2 = en2Var4.d) != null) {
                        long duration = dn2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - en2Var4.n.X, duration, 0L);
                        if (!fn2Var.r0 || fn2Var.u0) {
                            float f2 = k2;
                            fib fibVar2 = en2Var4.n;
                            float f3 = duration;
                            if (f2 > fibVar2.V * f3 && f2 < fibVar2.W * f3) {
                                z = true;
                                fib fibVar3 = en2Var4.n;
                                float f4 = duration;
                                k = Utilities.k(k2, (long) (fibVar3.W * f4), (long) (fibVar3.V * f4));
                                if (en2Var4.d.isPlaying() != z) {
                                    dn2 dn2Var5 = en2Var4.d;
                                    if (z) {
                                        dn2Var5.play();
                                    } else {
                                        dn2Var5.pause();
                                    }
                                }
                                dn2 dn2Var6 = en2Var4.d;
                                if (!fn2Var.z0) {
                                    fib fibVar4 = en2Var4.n;
                                    if (!fibVar4.Y && fn2Var.r0) {
                                        f = fibVar4.P;
                                        dn2Var6.setVolume(f);
                                        if (Math.abs((en2Var4.g >= 0 ? en2Var4.g : en2Var4.d.getCurrentPosition()) - k) <= 450 && en2Var4.g < 0) {
                                            dn2 dn2Var7 = en2Var4.d;
                                            en2Var4.g = k;
                                            dn2Var7.seekTo(k, fn2Var.t0, new wa2(en2Var4, b2));
                                        }
                                    }
                                }
                                f = 0.0f;
                                dn2Var6.setVolume(f);
                                if (Math.abs((en2Var4.g >= 0 ? en2Var4.g : en2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    dn2 dn2Var72 = en2Var4.d;
                                    en2Var4.g = k;
                                    dn2Var72.seekTo(k, fn2Var.t0, new wa2(en2Var4, b2));
                                }
                            }
                        }
                        z = false;
                        fib fibVar32 = en2Var4.n;
                        float f42 = duration;
                        k = Utilities.k(k2, (long) (fibVar32.W * f42), (long) (fibVar32.V * f42));
                        if (en2Var4.d.isPlaying() != z) {
                        }
                        dn2 dn2Var62 = en2Var4.d;
                        if (!fn2Var.z0) {
                        }
                        f = 0.0f;
                        dn2Var62.setVolume(f);
                        if (Math.abs((en2Var4.g >= 0 ? en2Var4.g : en2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                }
                rqe rqeVar = fn2Var.v0;
                if (rqeVar != null) {
                    rqeVar.setProgress(position);
                }
                tw8 tw8Var = fn2Var.w0;
                if (tw8Var != null) {
                    tw8Var.w(true);
                    fn2Var.w0.y(true);
                }
                if (fn2Var.r0 && fn2Var.u0) {
                    nm.i3(fn2Var.A0, (long) (1000.0f / nm.r));
                    break;
                }
                break;
            case 4:
                en2 en2Var5 = fn2Var.n0;
                if (en2Var5 != null) {
                    en2Var5.a(null);
                    fn2Var.q();
                    fn2Var.invalidate();
                    Runnable runnable2 = fn2Var.q0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                en2 en2Var6 = fn2Var.n0;
                if (en2Var6 != null && fn2Var.h.indexOf(en2Var6) >= 0) {
                    vm2 vm2Var2 = fn2Var.f;
                    int indexOf = vm2Var2.e.indexOf(en2Var6.h);
                    ArrayList arrayList = vm2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            um2 um2Var = (um2) arrayList2.get(i3);
                            if (um2Var.c != i2) {
                                sb.append("/");
                                i2 = um2Var.c;
                            }
                            sb.append(".");
                        }
                        vm2Var = new vm2(sb.toString());
                    }
                    if (vm2Var.e.size() <= 1) {
                        fn2Var.b();
                        fn2Var.invalidate();
                    }
                    fn2Var.o(vm2Var);
                    fn2Var.j0 = true;
                    fn2Var.q();
                    fn2Var.invalidate();
                    Runnable runnable3 = fn2Var.q0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    rlb rlbVar = ((glb) fn2Var).B0;
                    rlbVar.M0.a(false, true);
                    int size = vm2Var.e.size();
                    an2 an2Var = rlbVar.K0;
                    if (size > 1) {
                        rlbVar.D0 = vm2Var;
                        an2Var.a(new wm2(vm2Var, false), true);
                        rlbVar.K0.b(true, true);
                    } else {
                        an2Var.b(false, true);
                    }
                    rlbVar.m0(true);
                    kz4 kz4Var = rlbVar.Q0;
                    if (kz4Var != null) {
                        kz4Var.setMultipleOnClick(rlbVar.E0.i());
                        rlbVar.Q0.setMaxCount(Math.min(10, vm2.b() - rlbVar.E0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                en2 en2Var7 = fn2Var.n0;
                if (en2Var7 != null && (dn2Var3 = en2Var7.d) != null) {
                    dn2Var3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
