// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ol2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl2 b;

    public /* synthetic */ ol2(rl2 rl2Var, byte b) {
        this.a = b;
        this.b = rl2Var;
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
        bx bxVar;
        long j;
        bx bxVar2;
        boolean z;
        long k;
        float f;
        bx bxVar3;
        byte b = this.a;
        byte b2 = 10;
        il2 il2Var = null;
        rl2 rl2Var = this.b;
        switch (b) {
            case 0:
                if (!rl2Var.i0 && !rl2Var.r0) {
                    ql2 ql2Var = rl2Var.n0;
                    if (ql2Var != null && (bxVar = ql2Var.d) != null) {
                        bxVar.setVolume(0.0f);
                    }
                    ql2 ql2Var2 = rl2Var.k0;
                    rl2Var.n0 = ql2Var2;
                    if (ql2Var2 != null && ql2Var2.n != null) {
                        Runnable runnable = rl2Var.p0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        ql2 ql2Var3 = rl2Var.n0;
                        bx bxVar4 = ql2Var3.d;
                        if (bxVar4 != null) {
                            bxVar4.setVolume(ql2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(rl2Var.getContext());
                        ImageView imageView = new ImageView(rl2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, g2i.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(rl2Var.getContext());
                        of4.v(13.0f, 2131744119, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, g2i.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        wx5 I = wx5.I(rl2Var.a, rl2Var.b, rl2Var);
                        if (rl2Var.n0.n.K) {
                            kqa kqaVar = new kqa(rl2Var.getContext(), 0);
                            kqaVar.b = 0.0f;
                            kqaVar.c = 1.5f;
                            kqaVar.c(rl2Var.n0.n.P);
                            kqaVar.h = new af2(rl2Var, (byte) 25);
                            kqaVar.V = pm.M(220.0f);
                            I.q(kqaVar);
                            I.o(true);
                        }
                        I.k0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, rf6.M0(2131744229, null), new ol2(rl2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, rf6.M0(2131751521, null), new ol2(rl2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, g2i.o(ws7.w3, -2));
                        I.p = new ud((byte) 10);
                        I.i = (byte) 1;
                        I.m0 = true;
                        I.u = true;
                        I.v = false;
                        int M = pm.M(12.0f);
                        int M2 = pm.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new ol2(rl2Var, (byte) 6);
                        I.c0();
                        try {
                            rl2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                rl2Var.invalidate();
                break;
            case 2:
                if (rl2Var.j0) {
                    rl2Var.j0 = false;
                    rl2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = rl2Var.getPosition();
                ql2 mainPart = rl2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    bbb bbbVar = mainPart.n;
                    j = bbbVar.X + ((long) (bbbVar.V * bbbVar.h0));
                }
                for (int i = 0; i < rl2Var.h.size(); i++) {
                    ql2 ql2Var4 = (ql2) rl2Var.h.get(i);
                    if (ql2Var4.n != null && (bxVar2 = ql2Var4.d) != null) {
                        long duration = bxVar2.getDuration();
                        long k2 = Utilities.k((position + j) - ql2Var4.n.X, duration, 0L);
                        if (!rl2Var.r0 || rl2Var.u0) {
                            float f2 = k2;
                            bbb bbbVar2 = ql2Var4.n;
                            float f3 = duration;
                            if (f2 > bbbVar2.V * f3 && f2 < bbbVar2.W * f3) {
                                z = true;
                                bbb bbbVar3 = ql2Var4.n;
                                float f4 = duration;
                                k = Utilities.k(k2, (long) (bbbVar3.W * f4), (long) (bbbVar3.V * f4));
                                if (ql2Var4.d.isPlaying() != z) {
                                    bx bxVar5 = ql2Var4.d;
                                    if (z) {
                                        bxVar5.play();
                                    } else {
                                        bxVar5.pause();
                                    }
                                }
                                bx bxVar6 = ql2Var4.d;
                                if (!rl2Var.z0) {
                                    bbb bbbVar4 = ql2Var4.n;
                                    if (!bbbVar4.Y && rl2Var.r0) {
                                        f = bbbVar4.P;
                                        bxVar6.setVolume(f);
                                        if (Math.abs((ql2Var4.g >= 0 ? ql2Var4.g : ql2Var4.d.getCurrentPosition()) - k) <= 450 && ql2Var4.g < 0) {
                                            bx bxVar7 = ql2Var4.d;
                                            ql2Var4.g = k;
                                            bxVar7.seekTo(k, rl2Var.t0, new p92(ql2Var4, b2));
                                        }
                                    }
                                }
                                f = 0.0f;
                                bxVar6.setVolume(f);
                                if (Math.abs((ql2Var4.g >= 0 ? ql2Var4.g : ql2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    bx bxVar72 = ql2Var4.d;
                                    ql2Var4.g = k;
                                    bxVar72.seekTo(k, rl2Var.t0, new p92(ql2Var4, b2));
                                }
                            }
                        }
                        z = false;
                        bbb bbbVar32 = ql2Var4.n;
                        float f42 = duration;
                        k = Utilities.k(k2, (long) (bbbVar32.W * f42), (long) (bbbVar32.V * f42));
                        if (ql2Var4.d.isPlaying() != z) {
                        }
                        bx bxVar62 = ql2Var4.d;
                        if (!rl2Var.z0) {
                        }
                        f = 0.0f;
                        bxVar62.setVolume(f);
                        if (Math.abs((ql2Var4.g >= 0 ? ql2Var4.g : ql2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                }
                oze ozeVar = rl2Var.v0;
                if (ozeVar != null) {
                    ozeVar.setProgress(position);
                }
                ur8 ur8Var = rl2Var.w0;
                if (ur8Var != null) {
                    ur8Var.w(true);
                    rl2Var.w0.y(true);
                }
                if (rl2Var.r0 && rl2Var.u0) {
                    pm.i3(rl2Var.A0, (long) (1000.0f / pm.r));
                    break;
                }
                break;
            case 4:
                ql2 ql2Var5 = rl2Var.n0;
                if (ql2Var5 != null) {
                    ql2Var5.a(null);
                    rl2Var.q();
                    rl2Var.invalidate();
                    Runnable runnable2 = rl2Var.q0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                ql2 ql2Var6 = rl2Var.n0;
                if (ql2Var6 != null && rl2Var.h.indexOf(ql2Var6) >= 0) {
                    il2 il2Var2 = rl2Var.f;
                    int indexOf = il2Var2.e.indexOf(ql2Var6.h);
                    ArrayList arrayList = il2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            hl2 hl2Var = (hl2) arrayList2.get(i3);
                            if (hl2Var.c != i2) {
                                sb.append("/");
                                i2 = hl2Var.c;
                            }
                            sb.append(".");
                        }
                        il2Var = new il2(sb.toString());
                    }
                    if (il2Var.e.size() <= 1) {
                        rl2Var.b();
                        rl2Var.invalidate();
                    }
                    rl2Var.o(il2Var);
                    rl2Var.j0 = true;
                    rl2Var.q();
                    rl2Var.invalidate();
                    Runnable runnable3 = rl2Var.q0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    neb nebVar = ((ceb) rl2Var).B0;
                    nebVar.M0.a(false, true);
                    int size = il2Var.e.size();
                    nl2 nl2Var = nebVar.K0;
                    if (size > 1) {
                        nebVar.D0 = il2Var;
                        nl2Var.a(new jl2(il2Var, false), true);
                        nebVar.K0.b(true, true);
                    } else {
                        nl2Var.b(false, true);
                    }
                    nebVar.m0(true);
                    uw4 uw4Var = nebVar.Q0;
                    if (uw4Var != null) {
                        uw4Var.setMultipleOnClick(nebVar.E0.i());
                        nebVar.Q0.setMaxCount(Math.min(10, il2.b() - nebVar.E0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                ql2 ql2Var7 = rl2Var.n0;
                if (ql2Var7 != null && (bxVar3 = ql2Var7.d) != null) {
                    bxVar3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
