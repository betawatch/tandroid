// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sn2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn2 b;

    public /* synthetic */ sn2(wn2 wn2Var, byte b) {
        this.a = b;
        this.b = wn2Var;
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
        un2 un2Var;
        long j;
        un2 un2Var2;
        boolean z;
        boolean z2;
        long k;
        float f;
        un2 un2Var3;
        byte b = this.a;
        mn2 mn2Var = null;
        boolean z3 = true;
        wn2 wn2Var = this.b;
        switch (b) {
            case 0:
                if (!wn2Var.f0 && !wn2Var.o0) {
                    vn2 vn2Var = wn2Var.k0;
                    if (vn2Var != null && (un2Var = vn2Var.d) != null) {
                        un2Var.setVolume(0.0f);
                    }
                    vn2 vn2Var2 = wn2Var.h0;
                    wn2Var.k0 = vn2Var2;
                    if (vn2Var2 != null && vn2Var2.n != null) {
                        Runnable runnable = wn2Var.m0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        vn2 vn2Var3 = wn2Var.k0;
                        un2 un2Var4 = vn2Var3.d;
                        if (un2Var4 != null) {
                            un2Var4.setVolume(vn2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(wn2Var.getContext());
                        ImageView imageView = new ImageView(wn2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, l3f.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(wn2Var.getContext());
                        jo4.u(13.0f, 2131744262, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, l3f.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        v06 I = v06.I(wn2Var.a, wn2Var.b, wn2Var);
                        if (wn2Var.k0.n.K) {
                            xwa xwaVar = new xwa(wn2Var.getContext(), 0);
                            xwaVar.b = 0.0f;
                            xwaVar.c = 1.5f;
                            xwaVar.c(wn2Var.k0.n.P);
                            xwaVar.h = new ah2(wn2Var, (byte) 26);
                            xwaVar.S = bm.M(220.0f);
                            I.q(xwaVar);
                            I.o(true);
                        }
                        I.k0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, ki6.M0(2131744371, null), new sn2(wn2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, ki6.M0(2131751557, null), new sn2(wn2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, l3f.o(uv7.w3, -2));
                        I.p = new vc((byte) 10);
                        I.i = (byte) 1;
                        I.m0 = true;
                        I.u = true;
                        I.v = false;
                        int M = bm.M(12.0f);
                        int M2 = bm.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new sn2(wn2Var, (byte) 6);
                        I.c0();
                        try {
                            wn2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                wn2Var.invalidate();
                break;
            case 2:
                if (wn2Var.g0) {
                    wn2Var.g0 = false;
                    wn2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = wn2Var.getPosition();
                vn2 mainPart = wn2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    iib iibVar = mainPart.n;
                    j = iibVar.X + ((long) (iibVar.V * iibVar.h0));
                }
                int i = 0;
                while (i < wn2Var.h.size()) {
                    vn2 vn2Var4 = (vn2) wn2Var.h.get(i);
                    if (vn2Var4.n != null && (un2Var2 = vn2Var4.d) != null) {
                        long duration = un2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - vn2Var4.n.X, duration, 0L);
                        if (!wn2Var.o0 || wn2Var.r0) {
                            float f2 = k2;
                            iib iibVar2 = vn2Var4.n;
                            float f3 = duration;
                            if (f2 > iibVar2.V * f3 && f2 < iibVar2.W * f3) {
                                z = z3;
                                iib iibVar3 = vn2Var4.n;
                                float f4 = duration;
                                z2 = z;
                                k = Utilities.k(k2, (long) (iibVar3.W * f4), (long) (iibVar3.V * f4));
                                if (vn2Var4.d.isPlaying() != z2) {
                                    un2 un2Var5 = vn2Var4.d;
                                    if (z2) {
                                        un2Var5.play();
                                    } else {
                                        un2Var5.pause();
                                    }
                                }
                                un2 un2Var6 = vn2Var4.d;
                                if (!wn2Var.w0) {
                                    iib iibVar4 = vn2Var4.n;
                                    if (!iibVar4.Y && wn2Var.o0) {
                                        f = iibVar4.P;
                                        un2Var6.setVolume(f);
                                        if (Math.abs((vn2Var4.g >= 0 ? vn2Var4.g : vn2Var4.d.getCurrentPosition()) - k) <= 450 && vn2Var4.g < 0) {
                                            un2 un2Var7 = vn2Var4.d;
                                            vn2Var4.g = k;
                                            un2Var7.seekTo(k, wn2Var.q0, new pe2(vn2Var4, (byte) 8));
                                        }
                                    }
                                }
                                f = 0.0f;
                                un2Var6.setVolume(f);
                                if (Math.abs((vn2Var4.g >= 0 ? vn2Var4.g : vn2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    un2 un2Var72 = vn2Var4.d;
                                    vn2Var4.g = k;
                                    un2Var72.seekTo(k, wn2Var.q0, new pe2(vn2Var4, (byte) 8));
                                }
                            }
                        }
                        z = false;
                        iib iibVar32 = vn2Var4.n;
                        float f42 = duration;
                        z2 = z;
                        k = Utilities.k(k2, (long) (iibVar32.W * f42), (long) (iibVar32.V * f42));
                        if (vn2Var4.d.isPlaying() != z2) {
                        }
                        un2 un2Var62 = vn2Var4.d;
                        if (!wn2Var.w0) {
                        }
                        f = 0.0f;
                        un2Var62.setVolume(f);
                        if (Math.abs((vn2Var4.g >= 0 ? vn2Var4.g : vn2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                    i++;
                    z3 = true;
                }
                w2c w2cVar = wn2Var.s0;
                if (w2cVar != null) {
                    w2cVar.setProgress(position);
                }
                mv8 mv8Var = wn2Var.t0;
                if (mv8Var != null) {
                    mv8Var.w(true);
                    wn2Var.t0.y(true);
                }
                if (wn2Var.o0 && wn2Var.r0) {
                    bm.g3(wn2Var.x0, (long) (1000.0f / bm.r));
                    break;
                }
                break;
            case 4:
                vn2 vn2Var5 = wn2Var.k0;
                if (vn2Var5 != null) {
                    vn2Var5.a(null);
                    wn2Var.q();
                    wn2Var.invalidate();
                    Runnable runnable2 = wn2Var.n0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                vn2 vn2Var6 = wn2Var.k0;
                if (vn2Var6 != null && wn2Var.h.indexOf(vn2Var6) >= 0) {
                    mn2 mn2Var2 = wn2Var.f;
                    int indexOf = mn2Var2.e.indexOf(vn2Var6.h);
                    ArrayList arrayList = mn2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            ln2 ln2Var = (ln2) arrayList2.get(i3);
                            if (ln2Var.c != i2) {
                                sb.append("/");
                                i2 = ln2Var.c;
                            }
                            sb.append(".");
                        }
                        mn2Var = new mn2(sb.toString());
                    }
                    if (mn2Var.e.size() <= 1) {
                        wn2Var.b();
                        wn2Var.invalidate();
                    }
                    wn2Var.o(mn2Var);
                    wn2Var.g0 = true;
                    wn2Var.q();
                    wn2Var.invalidate();
                    Runnable runnable3 = wn2Var.n0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    zlb zlbVar = ((nlb) wn2Var).y0;
                    zlbVar.J0.a(false, true);
                    int size = mn2Var.e.size();
                    rn2 rn2Var = zlbVar.H0;
                    if (size > 1) {
                        zlbVar.A0 = mn2Var;
                        rn2Var.a(new nn2(mn2Var, false), true);
                        zlbVar.H0.b(true, true);
                    } else {
                        rn2Var.b(false, true);
                    }
                    zlbVar.m0(true);
                    ky4 ky4Var = zlbVar.N0;
                    if (ky4Var != null) {
                        ky4Var.setMultipleOnClick(zlbVar.B0.i());
                        zlbVar.N0.setMaxCount(Math.min(10, mn2.b() - zlbVar.B0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                vn2 vn2Var7 = wn2Var.k0;
                if (vn2Var7 != null && (un2Var3 = vn2Var7.d) != null) {
                    un2Var3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
