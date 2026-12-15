// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                        frameLayout.addView(imageView, x2f.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(wn2Var.getContext());
                        go4.u(13.0f, 2131744262, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, x2f.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        q06 I = q06.I(wn2Var.a, wn2Var.b, wn2Var);
                        if (wn2Var.k0.n.K) {
                            rwa rwaVar = new rwa(wn2Var.getContext(), 0);
                            rwaVar.b = 0.0f;
                            rwaVar.c = 1.5f;
                            rwaVar.c(wn2Var.k0.n.P);
                            rwaVar.h = new ah2(wn2Var, (byte) 25);
                            rwaVar.S = bm.M(220.0f);
                            I.q(rwaVar);
                            I.o(true);
                        }
                        I.k0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, fi6.M0(2131744371, null), new sn2(wn2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, fi6.M0(2131751557, null), new sn2(wn2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, x2f.o(ov7.w3, -2));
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
                    whb whbVar = mainPart.n;
                    j = whbVar.X + ((long) (whbVar.V * whbVar.h0));
                }
                int i = 0;
                while (i < wn2Var.h.size()) {
                    vn2 vn2Var4 = (vn2) wn2Var.h.get(i);
                    if (vn2Var4.n != null && (un2Var2 = vn2Var4.d) != null) {
                        long duration = un2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - vn2Var4.n.X, duration, 0L);
                        if (!wn2Var.o0 || wn2Var.r0) {
                            float f2 = k2;
                            whb whbVar2 = vn2Var4.n;
                            float f3 = duration;
                            if (f2 > whbVar2.V * f3 && f2 < whbVar2.W * f3) {
                                z = z3;
                                whb whbVar3 = vn2Var4.n;
                                float f4 = duration;
                                z2 = z;
                                k = Utilities.k(k2, (long) (whbVar3.W * f4), (long) (whbVar3.V * f4));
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
                                    whb whbVar4 = vn2Var4.n;
                                    if (!whbVar4.Y && wn2Var.o0) {
                                        f = whbVar4.P;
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
                        whb whbVar32 = vn2Var4.n;
                        float f42 = duration;
                        z2 = z;
                        k = Utilities.k(k2, (long) (whbVar32.W * f42), (long) (whbVar32.V * f42));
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
                k2c k2cVar = wn2Var.s0;
                if (k2cVar != null) {
                    k2cVar.setProgress(position);
                }
                gv8 gv8Var = wn2Var.t0;
                if (gv8Var != null) {
                    gv8Var.w(true);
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
                    nlb nlbVar = ((blb) wn2Var).y0;
                    nlbVar.J0.a(false, true);
                    int size = mn2Var.e.size();
                    rn2 rn2Var = nlbVar.H0;
                    if (size > 1) {
                        nlbVar.A0 = mn2Var;
                        rn2Var.a(new nn2(mn2Var, false), true);
                        nlbVar.H0.b(true, true);
                    } else {
                        rn2Var.b(false, true);
                    }
                    nlbVar.m0(true);
                    fy4 fy4Var = nlbVar.N0;
                    if (fy4Var != null) {
                        fy4Var.setMultipleOnClick(nlbVar.B0.i());
                        nlbVar.N0.setMaxCount(Math.min(10, mn2.b() - nlbVar.B0.getFilledCount()));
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
