// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nm2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rm2 b;

    public /* synthetic */ nm2(rm2 rm2Var, byte b) {
        this.a = b;
        this.b = rm2Var;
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
        pm2 pm2Var;
        long j;
        pm2 pm2Var2;
        boolean z;
        boolean z2;
        long k;
        float f;
        pm2 pm2Var3;
        byte b = this.a;
        hm2 hm2Var = null;
        boolean z3 = true;
        rm2 rm2Var = this.b;
        switch (b) {
            case 0:
                if (!rm2Var.f0 && !rm2Var.o0) {
                    qm2 qm2Var = rm2Var.k0;
                    if (qm2Var != null && (pm2Var = qm2Var.d) != null) {
                        pm2Var.setVolume(0.0f);
                    }
                    qm2 qm2Var2 = rm2Var.h0;
                    rm2Var.k0 = qm2Var2;
                    if (qm2Var2 != null && qm2Var2.n != null) {
                        Runnable runnable = rm2Var.m0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        qm2 qm2Var3 = rm2Var.k0;
                        pm2 pm2Var4 = qm2Var3.d;
                        if (pm2Var4 != null) {
                            pm2Var4.setVolume(qm2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(rm2Var.getContext());
                        ImageView imageView = new ImageView(rm2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, dve.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(rm2Var.getContext());
                        te4.u(13.0f, 2131744327, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, dve.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        bw5 G = bw5.G(rm2Var.a, rm2Var.b, rm2Var);
                        if (rm2Var.k0.n.K) {
                            aqa aqaVar = new aqa(rm2Var.getContext(), 0);
                            aqaVar.b = 0.0f;
                            aqaVar.c = 1.5f;
                            aqaVar.c(rm2Var.k0.n.P);
                            aqaVar.h = new zf2(rm2Var, (byte) 25);
                            aqaVar.S = hm.L(220.0f);
                            G.p(aqaVar);
                            G.n(true);
                        }
                        G.Z = (short) 220;
                        G.b(R.drawable.menu_camera_retake, nd6.M0(2131744436, null), new nm2(rm2Var, (byte) 4), false);
                        G.b(R.drawable.msg_delete, nd6.M0(2131751531, null), new nm2(rm2Var, (byte) 5), true);
                        G.n(true);
                        G.q(frameLayout, dve.o(op7.w3, -2));
                        G.p = new kd((byte) 10);
                        G.i = (byte) 1;
                        G.b0 = true;
                        G.u = true;
                        G.v = false;
                        int L = hm.L(12.0f);
                        int L2 = hm.L(10.0f);
                        G.l = L;
                        G.k = L2;
                        G.p = new nm2(rm2Var, (byte) 6);
                        G.a0();
                        try {
                            rm2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                rm2Var.invalidate();
                break;
            case 2:
                if (rm2Var.g0) {
                    rm2Var.g0 = false;
                    rm2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = rm2Var.getPosition();
                qm2 mainPart = rm2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    zab zabVar = mainPart.n;
                    j = zabVar.X + ((long) (zabVar.V * zabVar.h0));
                }
                int i = 0;
                while (i < rm2Var.h.size()) {
                    qm2 qm2Var4 = (qm2) rm2Var.h.get(i);
                    if (qm2Var4.n != null && (pm2Var2 = qm2Var4.d) != null) {
                        long duration = pm2Var2.getDuration();
                        long k2 = Utilities.k((position + j) - qm2Var4.n.X, duration, 0L);
                        if (!rm2Var.o0 || rm2Var.r0) {
                            float f2 = k2;
                            zab zabVar2 = qm2Var4.n;
                            float f3 = duration;
                            if (f2 > zabVar2.V * f3 && f2 < zabVar2.W * f3) {
                                z = z3;
                                zab zabVar3 = qm2Var4.n;
                                float f4 = duration;
                                z2 = z;
                                k = Utilities.k(k2, (long) (zabVar3.W * f4), (long) (zabVar3.V * f4));
                                if (qm2Var4.d.isPlaying() != z2) {
                                    pm2 pm2Var5 = qm2Var4.d;
                                    if (z2) {
                                        pm2Var5.play();
                                    } else {
                                        pm2Var5.pause();
                                    }
                                }
                                pm2 pm2Var6 = qm2Var4.d;
                                if (!rm2Var.w0) {
                                    zab zabVar4 = qm2Var4.n;
                                    if (!zabVar4.Y && rm2Var.o0) {
                                        f = zabVar4.P;
                                        pm2Var6.setVolume(f);
                                        if (Math.abs((qm2Var4.g >= 0 ? qm2Var4.g : qm2Var4.d.getCurrentPosition()) - k) <= 450 && qm2Var4.g < 0) {
                                            pm2 pm2Var7 = qm2Var4.d;
                                            qm2Var4.g = k;
                                            pm2Var7.seekTo(k, rm2Var.q0, new rd2(qm2Var4, (byte) 8));
                                        }
                                    }
                                }
                                f = 0.0f;
                                pm2Var6.setVolume(f);
                                if (Math.abs((qm2Var4.g >= 0 ? qm2Var4.g : qm2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    pm2 pm2Var72 = qm2Var4.d;
                                    qm2Var4.g = k;
                                    pm2Var72.seekTo(k, rm2Var.q0, new rd2(qm2Var4, (byte) 8));
                                }
                            }
                        }
                        z = false;
                        zab zabVar32 = qm2Var4.n;
                        float f42 = duration;
                        z2 = z;
                        k = Utilities.k(k2, (long) (zabVar32.W * f42), (long) (zabVar32.V * f42));
                        if (qm2Var4.d.isPlaying() != z2) {
                        }
                        pm2 pm2Var62 = qm2Var4.d;
                        if (!rm2Var.w0) {
                        }
                        f = 0.0f;
                        pm2Var62.setVolume(f);
                        if (Math.abs((qm2Var4.g >= 0 ? qm2Var4.g : qm2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                    i++;
                    z3 = true;
                }
                mvb mvbVar = rm2Var.s0;
                if (mvbVar != null) {
                    mvbVar.setProgress(position);
                }
                ap8 ap8Var = rm2Var.t0;
                if (ap8Var != null) {
                    ap8Var.w(true);
                    rm2Var.t0.y(true);
                }
                if (rm2Var.o0 && rm2Var.r0) {
                    hm.d3(rm2Var.x0, (long) (1000.0f / hm.r));
                    break;
                }
                break;
            case 4:
                qm2 qm2Var5 = rm2Var.k0;
                if (qm2Var5 != null) {
                    qm2Var5.a(null);
                    rm2Var.q();
                    rm2Var.invalidate();
                    Runnable runnable2 = rm2Var.n0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                qm2 qm2Var6 = rm2Var.k0;
                if (qm2Var6 != null && rm2Var.h.indexOf(qm2Var6) >= 0) {
                    hm2 hm2Var2 = rm2Var.f;
                    int indexOf = hm2Var2.e.indexOf(qm2Var6.h);
                    ArrayList arrayList = hm2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            gm2 gm2Var = (gm2) arrayList2.get(i3);
                            if (gm2Var.c != i2) {
                                sb.append("/");
                                i2 = gm2Var.c;
                            }
                            sb.append(".");
                        }
                        hm2Var = new hm2(sb.toString());
                    }
                    if (hm2Var.e.size() <= 1) {
                        rm2Var.b();
                        rm2Var.invalidate();
                    }
                    rm2Var.o(hm2Var);
                    rm2Var.g0 = true;
                    rm2Var.q();
                    rm2Var.invalidate();
                    Runnable runnable3 = rm2Var.n0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    seb sebVar = ((geb) rm2Var).y0;
                    sebVar.J0.a(false, true);
                    int size = hm2Var.e.size();
                    mm2 mm2Var = sebVar.H0;
                    if (size > 1) {
                        sebVar.A0 = hm2Var;
                        mm2Var.a(new im2(hm2Var, false), true);
                        sebVar.H0.b(true, true);
                    } else {
                        mm2Var.b(false, true);
                    }
                    sebVar.m0(true);
                    jv4 jv4Var = sebVar.N0;
                    if (jv4Var != null) {
                        jv4Var.setMultipleOnClick(sebVar.B0.i());
                        sebVar.N0.setMaxCount(Math.min(10, hm2.b() - sebVar.B0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                qm2 qm2Var7 = rm2Var.k0;
                if (qm2Var7 != null && (pm2Var3 = qm2Var7.d) != null) {
                    pm2Var3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
