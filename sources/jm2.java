// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jm2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm2 b;

    public /* synthetic */ jm2(nm2 nm2Var, byte b) {
        this.a = b;
        this.b = nm2Var;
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
        lm2 lm2Var;
        long j;
        lm2 lm2Var2;
        boolean z;
        boolean z2;
        long k;
        float f;
        lm2 lm2Var3;
        byte b = this.a;
        dm2 dm2Var = null;
        boolean z3 = true;
        nm2 nm2Var = this.b;
        switch (b) {
            case 0:
                if (!nm2Var.f0 && !nm2Var.o0) {
                    mm2 mm2Var = nm2Var.k0;
                    if (mm2Var != null && (lm2Var = mm2Var.d) != null) {
                        lm2Var.setVolume(0.0f);
                    }
                    mm2 mm2Var2 = nm2Var.h0;
                    nm2Var.k0 = mm2Var2;
                    if (mm2Var2 != null && mm2Var2.n != null) {
                        Runnable runnable = nm2Var.m0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        mm2 mm2Var3 = nm2Var.k0;
                        lm2 lm2Var4 = mm2Var3.d;
                        if (lm2Var4 != null) {
                            lm2Var4.setVolume(mm2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(nm2Var.getContext());
                        ImageView imageView = new ImageView(nm2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, vxe.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(nm2Var.getContext());
                        nf4.v(13.0f, 2131744346, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, vxe.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        hx5 I = hx5.I(nm2Var.a, nm2Var.b, nm2Var);
                        if (nm2Var.k0.n.K) {
                            esa esaVar = new esa(nm2Var.getContext(), 0);
                            esaVar.b = 0.0f;
                            esaVar.c = 1.5f;
                            esaVar.c(nm2Var.k0.n.P);
                            esaVar.h = new wf2(nm2Var, (byte) 25);
                            esaVar.S = gl.M(220.0f);
                            I.q(esaVar);
                            I.o(true);
                        }
                        I.e0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, ue6.M0(2131744455, null), new jm2(nm2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, ue6.M0(2131751555, null), new jm2(nm2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, vxe.o(or7.w3, -2));
                        I.p = new jc((byte) 10);
                        I.i = (byte) 1;
                        I.g0 = true;
                        I.u = true;
                        I.v = false;
                        int M = gl.M(12.0f);
                        int M2 = gl.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new jm2(nm2Var, (byte) 6);
                        I.c0();
                        try {
                            nm2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                nm2Var.invalidate();
                break;
            case 2:
                if (nm2Var.g0) {
                    nm2Var.g0 = false;
                    nm2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = nm2Var.getPosition();
                mm2 mainPart = nm2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    ddb ddbVar = mainPart.n;
                    j = ddbVar.X + ((long) (ddbVar.V * ddbVar.h0));
                }
                int i = 0;
                while (i < nm2Var.h.size()) {
                    mm2 mm2Var4 = (mm2) nm2Var.h.get(i);
                    if (mm2Var4.n != null && (lm2Var2 = mm2Var4.d) != null) {
                        long duration = lm2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - mm2Var4.n.X, duration, 0L);
                        if (!nm2Var.o0 || nm2Var.r0) {
                            float f2 = k2;
                            ddb ddbVar2 = mm2Var4.n;
                            float f3 = duration;
                            if (f2 > ddbVar2.V * f3 && f2 < ddbVar2.W * f3) {
                                z = z3;
                                ddb ddbVar3 = mm2Var4.n;
                                float f4 = duration;
                                z2 = z;
                                k = Utilities.k(k2, (long) (ddbVar3.W * f4), (long) (ddbVar3.V * f4));
                                if (mm2Var4.d.isPlaying() != z2) {
                                    lm2 lm2Var5 = mm2Var4.d;
                                    if (z2) {
                                        lm2Var5.play();
                                    } else {
                                        lm2Var5.pause();
                                    }
                                }
                                lm2 lm2Var6 = mm2Var4.d;
                                if (!nm2Var.w0) {
                                    ddb ddbVar4 = mm2Var4.n;
                                    if (!ddbVar4.Y && nm2Var.o0) {
                                        f = ddbVar4.P;
                                        lm2Var6.setVolume(f);
                                        if (Math.abs((mm2Var4.g >= 0 ? mm2Var4.g : mm2Var4.d.getCurrentPosition()) - k) <= 450 && mm2Var4.g < 0) {
                                            lm2 lm2Var7 = mm2Var4.d;
                                            mm2Var4.g = k;
                                            lm2Var7.seekTo(k, nm2Var.q0, new od2(mm2Var4, (byte) 8));
                                        }
                                    }
                                }
                                f = 0.0f;
                                lm2Var6.setVolume(f);
                                if (Math.abs((mm2Var4.g >= 0 ? mm2Var4.g : mm2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    lm2 lm2Var72 = mm2Var4.d;
                                    mm2Var4.g = k;
                                    lm2Var72.seekTo(k, nm2Var.q0, new od2(mm2Var4, (byte) 8));
                                }
                            }
                        }
                        z = false;
                        ddb ddbVar32 = mm2Var4.n;
                        float f42 = duration;
                        z2 = z;
                        k = Utilities.k(k2, (long) (ddbVar32.W * f42), (long) (ddbVar32.V * f42));
                        if (mm2Var4.d.isPlaying() != z2) {
                        }
                        lm2 lm2Var62 = mm2Var4.d;
                        if (!nm2Var.w0) {
                        }
                        f = 0.0f;
                        lm2Var62.setVolume(f);
                        if (Math.abs((mm2Var4.g >= 0 ? mm2Var4.g : mm2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                    i++;
                    z3 = true;
                }
                pxb pxbVar = nm2Var.s0;
                if (pxbVar != null) {
                    pxbVar.setProgress(position);
                }
                er8 er8Var = nm2Var.t0;
                if (er8Var != null) {
                    er8Var.w(true);
                    nm2Var.t0.y(true);
                }
                if (nm2Var.o0 && nm2Var.r0) {
                    gl.e3(nm2Var.x0, (long) (1000.0f / gl.r));
                    break;
                }
                break;
            case 4:
                mm2 mm2Var5 = nm2Var.k0;
                if (mm2Var5 != null) {
                    mm2Var5.a(null);
                    nm2Var.q();
                    nm2Var.invalidate();
                    Runnable runnable2 = nm2Var.n0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                mm2 mm2Var6 = nm2Var.k0;
                if (mm2Var6 != null && nm2Var.h.indexOf(mm2Var6) >= 0) {
                    dm2 dm2Var2 = nm2Var.f;
                    int indexOf = dm2Var2.e.indexOf(mm2Var6.h);
                    ArrayList arrayList = dm2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            cm2 cm2Var = (cm2) arrayList2.get(i3);
                            if (cm2Var.c != i2) {
                                sb.append("/");
                                i2 = cm2Var.c;
                            }
                            sb.append(".");
                        }
                        dm2Var = new dm2(sb.toString());
                    }
                    if (dm2Var.e.size() <= 1) {
                        nm2Var.b();
                        nm2Var.invalidate();
                    }
                    nm2Var.o(dm2Var);
                    nm2Var.g0 = true;
                    nm2Var.q();
                    nm2Var.invalidate();
                    Runnable runnable3 = nm2Var.n0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    vgb vgbVar = ((jgb) nm2Var).y0;
                    vgbVar.J0.a(false, true);
                    int size = dm2Var.e.size();
                    im2 im2Var = vgbVar.H0;
                    if (size > 1) {
                        vgbVar.A0 = dm2Var;
                        im2Var.a(new em2(dm2Var, false), true);
                        vgbVar.H0.b(true, true);
                    } else {
                        im2Var.b(false, true);
                    }
                    vgbVar.m0(true);
                    fw4 fw4Var = vgbVar.N0;
                    if (fw4Var != null) {
                        fw4Var.setMultipleOnClick(vgbVar.B0.i());
                        vgbVar.N0.setMaxCount(Math.min(10, dm2.b() - vgbVar.B0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                mm2 mm2Var7 = nm2Var.k0;
                if (mm2Var7 != null && (lm2Var3 = mm2Var7.d) != null) {
                    lm2Var3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
