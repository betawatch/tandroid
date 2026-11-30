// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pl2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl2 b;

    public /* synthetic */ pl2(tl2 tl2Var, byte b) {
        this.a = b;
        this.b = tl2Var;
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
        rl2 rl2Var;
        long j;
        rl2 rl2Var2;
        boolean z;
        long k;
        float f;
        rl2 rl2Var3;
        byte b = this.a;
        byte b2 = 6;
        jl2 jl2Var = null;
        tl2 tl2Var = this.b;
        switch (b) {
            case 0:
                if (!tl2Var.f0 && !tl2Var.o0) {
                    sl2 sl2Var = tl2Var.k0;
                    if (sl2Var != null && (rl2Var = sl2Var.d) != null) {
                        rl2Var.setVolume(0.0f);
                    }
                    sl2 sl2Var2 = tl2Var.h0;
                    tl2Var.k0 = sl2Var2;
                    if (sl2Var2 != null && sl2Var2.n != null) {
                        Runnable runnable = tl2Var.m0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        sl2 sl2Var3 = tl2Var.k0;
                        rl2 rl2Var4 = sl2Var3.d;
                        if (rl2Var4 != null) {
                            rl2Var4.setVolume(sl2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(tl2Var.getContext());
                        ImageView imageView = new ImageView(tl2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, que.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(tl2Var.getContext());
                        me4.u(13.0f, 2131744351, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, que.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        gv5 I = gv5.I(tl2Var.a, tl2Var.b, tl2Var);
                        if (tl2Var.k0.n.K) {
                            rpa rpaVar = new rpa(tl2Var.getContext(), 0);
                            rpaVar.b = 0.0f;
                            rpaVar.c = 1.5f;
                            rpaVar.c(tl2Var.k0.n.P);
                            rpaVar.h = new cf2(tl2Var, (byte) 25);
                            rpaVar.S = gl.M(220.0f);
                            I.q(rpaVar);
                            I.o(true);
                        }
                        I.e0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, sc6.M0(2131744460, null), new pl2(tl2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, sc6.M0(2131751555, null), new pl2(tl2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, que.o(ep7.w3, -2));
                        I.p = new jc((byte) 10);
                        I.i = (byte) 1;
                        I.g0 = true;
                        I.u = true;
                        I.v = false;
                        int M = gl.M(12.0f);
                        int M2 = gl.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new pl2(tl2Var, b2);
                        I.c0();
                        try {
                            tl2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                tl2Var.invalidate();
                break;
            case 2:
                if (tl2Var.g0) {
                    tl2Var.g0 = false;
                    tl2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = tl2Var.getPosition();
                sl2 mainPart = tl2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    rab rabVar = mainPart.n;
                    j = rabVar.X + ((long) (rabVar.V * rabVar.h0));
                }
                for (int i = 0; i < tl2Var.h.size(); i++) {
                    sl2 sl2Var4 = (sl2) tl2Var.h.get(i);
                    if (sl2Var4.n != null && (rl2Var2 = sl2Var4.d) != null) {
                        long duration = rl2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - sl2Var4.n.X, duration, 0L);
                        if (!tl2Var.o0 || tl2Var.r0) {
                            float f2 = k2;
                            rab rabVar2 = sl2Var4.n;
                            float f3 = duration;
                            if (f2 > rabVar2.V * f3 && f2 < rabVar2.W * f3) {
                                z = true;
                                rab rabVar3 = sl2Var4.n;
                                float f4 = duration;
                                k = Utilities.k(k2, (long) (rabVar3.W * f4), (long) (rabVar3.V * f4));
                                if (sl2Var4.d.isPlaying() != z) {
                                    rl2 rl2Var5 = sl2Var4.d;
                                    if (z) {
                                        rl2Var5.play();
                                    } else {
                                        rl2Var5.pause();
                                    }
                                }
                                rl2 rl2Var6 = sl2Var4.d;
                                if (!tl2Var.w0) {
                                    rab rabVar4 = sl2Var4.n;
                                    if (!rabVar4.Y && tl2Var.o0) {
                                        f = rabVar4.P;
                                        rl2Var6.setVolume(f);
                                        if (Math.abs((sl2Var4.g >= 0 ? sl2Var4.g : sl2Var4.d.getCurrentPosition()) - k) <= 450 && sl2Var4.g < 0) {
                                            rl2 rl2Var7 = sl2Var4.d;
                                            sl2Var4.g = k;
                                            rl2Var7.seekTo(k, tl2Var.q0, new ee2(sl2Var4, (byte) 6));
                                        }
                                    }
                                }
                                f = 0.0f;
                                rl2Var6.setVolume(f);
                                if (Math.abs((sl2Var4.g >= 0 ? sl2Var4.g : sl2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    rl2 rl2Var72 = sl2Var4.d;
                                    sl2Var4.g = k;
                                    rl2Var72.seekTo(k, tl2Var.q0, new ee2(sl2Var4, (byte) 6));
                                }
                            }
                        }
                        z = false;
                        rab rabVar32 = sl2Var4.n;
                        float f42 = duration;
                        k = Utilities.k(k2, (long) (rabVar32.W * f42), (long) (rabVar32.V * f42));
                        if (sl2Var4.d.isPlaying() != z) {
                        }
                        rl2 rl2Var62 = sl2Var4.d;
                        if (!tl2Var.w0) {
                        }
                        f = 0.0f;
                        rl2Var62.setVolume(f);
                        if (Math.abs((sl2Var4.g >= 0 ? sl2Var4.g : sl2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                }
                avb avbVar = tl2Var.s0;
                if (avbVar != null) {
                    avbVar.setProgress(position);
                }
                ro8 ro8Var = tl2Var.t0;
                if (ro8Var != null) {
                    ro8Var.w(true);
                    tl2Var.t0.y(true);
                }
                if (tl2Var.o0 && tl2Var.r0) {
                    gl.e3(tl2Var.x0, (long) (1000.0f / gl.r));
                    break;
                }
                break;
            case 4:
                sl2 sl2Var5 = tl2Var.k0;
                if (sl2Var5 != null) {
                    sl2Var5.a(null);
                    tl2Var.q();
                    tl2Var.invalidate();
                    Runnable runnable2 = tl2Var.n0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                sl2 sl2Var6 = tl2Var.k0;
                if (sl2Var6 != null && tl2Var.h.indexOf(sl2Var6) >= 0) {
                    jl2 jl2Var2 = tl2Var.f;
                    int indexOf = jl2Var2.e.indexOf(sl2Var6.h);
                    ArrayList arrayList = jl2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            il2 il2Var = (il2) arrayList2.get(i3);
                            if (il2Var.c != i2) {
                                sb.append("/");
                                i2 = il2Var.c;
                            }
                            sb.append(".");
                        }
                        jl2Var = new jl2(sb.toString());
                    }
                    if (jl2Var.e.size() <= 1) {
                        tl2Var.b();
                        tl2Var.invalidate();
                    }
                    tl2Var.o(jl2Var);
                    tl2Var.g0 = true;
                    tl2Var.q();
                    tl2Var.invalidate();
                    Runnable runnable3 = tl2Var.n0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    jeb jebVar = ((xdb) tl2Var).y0;
                    jebVar.J0.a(false, true);
                    int size = jl2Var.e.size();
                    ol2 ol2Var = jebVar.H0;
                    if (size > 1) {
                        jebVar.A0 = jl2Var;
                        ol2Var.a(new kl2(jl2Var, false), true);
                        jebVar.H0.b(true, true);
                    } else {
                        ol2Var.b(false, true);
                    }
                    jebVar.m0(true);
                    wu4 wu4Var = jebVar.N0;
                    if (wu4Var != null) {
                        wu4Var.setMultipleOnClick(jebVar.B0.i());
                        jebVar.N0.setMaxCount(Math.min(10, jl2.b() - jebVar.B0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                sl2 sl2Var7 = tl2Var.k0;
                if (sl2Var7 != null && (rl2Var3 = sl2Var7.d) != null) {
                    rl2Var3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
