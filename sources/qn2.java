// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qn2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ un2 b;

    public /* synthetic */ qn2(un2 un2Var, byte b) {
        this.a = b;
        this.b = un2Var;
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
        sn2 sn2Var;
        long j;
        sn2 sn2Var2;
        boolean z;
        boolean z2;
        long k;
        float f;
        sn2 sn2Var3;
        byte b = this.a;
        kn2 kn2Var = null;
        boolean z3 = true;
        un2 un2Var = this.b;
        switch (b) {
            case 0:
                if (!un2Var.f0 && !un2Var.o0) {
                    tn2 tn2Var = un2Var.k0;
                    if (tn2Var != null && (sn2Var = tn2Var.d) != null) {
                        sn2Var.setVolume(0.0f);
                    }
                    tn2 tn2Var2 = un2Var.h0;
                    un2Var.k0 = tn2Var2;
                    if (tn2Var2 != null && tn2Var2.n != null) {
                        Runnable runnable = un2Var.m0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        tn2 tn2Var3 = un2Var.k0;
                        sn2 sn2Var4 = tn2Var3.d;
                        if (sn2Var4 != null) {
                            sn2Var4.setVolume(tn2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(un2Var.getContext());
                        ImageView imageView = new ImageView(un2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, n6f.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(un2Var.getContext());
                        ho4.u(13.0f, 2131744183, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, n6f.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        g16 I = g16.I(un2Var.a, un2Var.b, un2Var);
                        if (un2Var.k0.n.K) {
                            wya wyaVar = new wya(un2Var.getContext(), 0);
                            wyaVar.b = 0.0f;
                            wyaVar.c = 1.5f;
                            wyaVar.c(un2Var.k0.n.P);
                            wyaVar.h = new ah2(un2Var, (byte) 26);
                            wyaVar.S = bm.M(220.0f);
                            I.q(wyaVar);
                            I.o(true);
                        }
                        I.k0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, wi6.M0(2131744292, null), new qn2(un2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, wi6.M0(2131751554, null), new qn2(un2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, n6f.o(xw7.w3, -2));
                        I.p = new vc((byte) 10);
                        I.i = (byte) 1;
                        I.m0 = true;
                        I.u = true;
                        I.v = false;
                        int M = bm.M(12.0f);
                        int M2 = bm.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new qn2(un2Var, (byte) 6);
                        I.c0();
                        try {
                            un2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                un2Var.invalidate();
                break;
            case 2:
                if (un2Var.g0) {
                    un2Var.g0 = false;
                    un2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = un2Var.getPosition();
                tn2 mainPart = un2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    hkb hkbVar = mainPart.n;
                    j = hkbVar.X + ((long) (hkbVar.V * hkbVar.h0));
                }
                int i = 0;
                while (i < un2Var.h.size()) {
                    tn2 tn2Var4 = (tn2) un2Var.h.get(i);
                    if (tn2Var4.n != null && (sn2Var2 = tn2Var4.d) != null) {
                        long duration = sn2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - tn2Var4.n.X, duration, 0L);
                        if (!un2Var.o0 || un2Var.r0) {
                            float f2 = k2;
                            hkb hkbVar2 = tn2Var4.n;
                            float f3 = duration;
                            if (f2 > hkbVar2.V * f3 && f2 < hkbVar2.W * f3) {
                                z = z3;
                                hkb hkbVar3 = tn2Var4.n;
                                float f4 = duration;
                                z2 = z;
                                k = Utilities.k(k2, (long) (hkbVar3.W * f4), (long) (hkbVar3.V * f4));
                                if (tn2Var4.d.isPlaying() != z2) {
                                    sn2 sn2Var5 = tn2Var4.d;
                                    if (z2) {
                                        sn2Var5.play();
                                    } else {
                                        sn2Var5.pause();
                                    }
                                }
                                sn2 sn2Var6 = tn2Var4.d;
                                if (!un2Var.w0) {
                                    hkb hkbVar4 = tn2Var4.n;
                                    if (!hkbVar4.Y && un2Var.o0) {
                                        f = hkbVar4.P;
                                        sn2Var6.setVolume(f);
                                        if (Math.abs((tn2Var4.g >= 0 ? tn2Var4.g : tn2Var4.d.getCurrentPosition()) - k) <= 450 && tn2Var4.g < 0) {
                                            sn2 sn2Var7 = tn2Var4.d;
                                            tn2Var4.g = k;
                                            sn2Var7.seekTo(k, un2Var.q0, new pe2(tn2Var4, (byte) 8));
                                        }
                                    }
                                }
                                f = 0.0f;
                                sn2Var6.setVolume(f);
                                if (Math.abs((tn2Var4.g >= 0 ? tn2Var4.g : tn2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    sn2 sn2Var72 = tn2Var4.d;
                                    tn2Var4.g = k;
                                    sn2Var72.seekTo(k, un2Var.q0, new pe2(tn2Var4, (byte) 8));
                                }
                            }
                        }
                        z = false;
                        hkb hkbVar32 = tn2Var4.n;
                        float f42 = duration;
                        z2 = z;
                        k = Utilities.k(k2, (long) (hkbVar32.W * f42), (long) (hkbVar32.V * f42));
                        if (tn2Var4.d.isPlaying() != z2) {
                        }
                        sn2 sn2Var62 = tn2Var4.d;
                        if (!un2Var.w0) {
                        }
                        f = 0.0f;
                        sn2Var62.setVolume(f);
                        if (Math.abs((tn2Var4.g >= 0 ? tn2Var4.g : tn2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                    i++;
                    z3 = true;
                }
                m5c m5cVar = un2Var.s0;
                if (m5cVar != null) {
                    m5cVar.setProgress(position);
                }
                cx8 cx8Var = un2Var.t0;
                if (cx8Var != null) {
                    cx8Var.w(true);
                    un2Var.t0.y(true);
                }
                if (un2Var.o0 && un2Var.r0) {
                    bm.h3(un2Var.x0, (long) (1000.0f / bm.r));
                    break;
                }
                break;
            case 4:
                tn2 tn2Var5 = un2Var.k0;
                if (tn2Var5 != null) {
                    tn2Var5.a(null);
                    un2Var.q();
                    un2Var.invalidate();
                    Runnable runnable2 = un2Var.n0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                tn2 tn2Var6 = un2Var.k0;
                if (tn2Var6 != null && un2Var.h.indexOf(tn2Var6) >= 0) {
                    kn2 kn2Var2 = un2Var.f;
                    int indexOf = kn2Var2.e.indexOf(tn2Var6.h);
                    ArrayList arrayList = kn2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            jn2 jn2Var = (jn2) arrayList2.get(i3);
                            if (jn2Var.c != i2) {
                                sb.append("/");
                                i2 = jn2Var.c;
                            }
                            sb.append(".");
                        }
                        kn2Var = new kn2(sb.toString());
                    }
                    if (kn2Var.e.size() <= 1) {
                        un2Var.b();
                        un2Var.invalidate();
                    }
                    un2Var.o(kn2Var);
                    un2Var.g0 = true;
                    un2Var.q();
                    un2Var.invalidate();
                    Runnable runnable3 = un2Var.n0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    xnb xnbVar = ((mnb) un2Var).y0;
                    xnbVar.J0.a(false, true);
                    int size = kn2Var.e.size();
                    pn2 pn2Var = xnbVar.H0;
                    if (size > 1) {
                        xnbVar.A0 = kn2Var;
                        pn2Var.a(new ln2(kn2Var, false), true);
                        xnbVar.H0.b(true, true);
                    } else {
                        pn2Var.b(false, true);
                    }
                    xnbVar.m0(true);
                    oy4 oy4Var = xnbVar.N0;
                    if (oy4Var != null) {
                        oy4Var.setMultipleOnClick(xnbVar.B0.i());
                        xnbVar.N0.setMaxCount(Math.min(10, kn2.b() - xnbVar.B0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                tn2 tn2Var7 = un2Var.k0;
                if (tn2Var7 != null && (sn2Var3 = tn2Var7.d) != null) {
                    sn2Var3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
