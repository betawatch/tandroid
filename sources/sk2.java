// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class sk2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk2 b;

    public /* synthetic */ sk2(vk2 vk2Var, byte b) {
        this.a = b;
        this.b = vk2Var;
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
        mk2 mk2Var = null;
        vk2 vk2Var = this.b;
        switch (b) {
            case 0:
                if (!vk2Var.i0 && !vk2Var.r0) {
                    uk2 uk2Var = vk2Var.n0;
                    if (uk2Var != null && (bxVar = uk2Var.d) != null) {
                        bxVar.setVolume(0.0f);
                    }
                    uk2 uk2Var2 = vk2Var.k0;
                    vk2Var.n0 = uk2Var2;
                    if (uk2Var2 != null && uk2Var2.n != null) {
                        Runnable runnable = vk2Var.p0;
                        if (runnable != null) {
                            runnable.run();
                        }
                        uk2 uk2Var3 = vk2Var.n0;
                        bx bxVar4 = uk2Var3.d;
                        if (bxVar4 != null) {
                            bxVar4.setVolume(uk2Var3.n.P);
                        }
                        FrameLayout frameLayout = new FrameLayout(vk2Var.getContext());
                        ImageView imageView = new ImageView(vk2Var.getContext());
                        imageView.setImageResource(R.drawable.menu_lightbulb);
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        frameLayout.addView(imageView, f2i.d(24, 24.0f, 19, 12.0f, 12.0f, 12.0f, 12.0f));
                        TextView textView = new TextView(vk2Var.getContext());
                        vd4.v(13.0f, 2131744084, 1, textView, null);
                        textView.setTextColor(-1);
                        frameLayout.addView(textView, f2i.d(-1, -2.0f, 23, 47.0f, 8.0f, 24.0f, 8.0f));
                        uv5 I = uv5.I(vk2Var.a, vk2Var.b, vk2Var);
                        if (vk2Var.n0.n.K) {
                            ola olaVar = new ola(vk2Var.getContext(), 0);
                            olaVar.b = 0.0f;
                            olaVar.c = 1.5f;
                            olaVar.c(vk2Var.n0.n.P);
                            olaVar.h = new fe2(vk2Var, (byte) 25);
                            olaVar.V = pm.M(220.0f);
                            I.q(olaVar);
                            I.o(true);
                        }
                        I.k0 = (short) 220;
                        I.b(R.drawable.menu_camera_retake, md6.M0(2131744194, null), new sk2(vk2Var, (byte) 4), false);
                        I.b(R.drawable.msg_delete, md6.M0(2131751521, null), new sk2(vk2Var, (byte) 5), true);
                        I.o(true);
                        I.r(frameLayout, f2i.o(jq7.w3, -2));
                        I.p = new ud((byte) 10);
                        I.i = (byte) 1;
                        I.m0 = true;
                        I.u = true;
                        I.v = false;
                        int M = pm.M(12.0f);
                        int M2 = pm.M(10.0f);
                        I.l = M;
                        I.k = M2;
                        I.p = new sk2(vk2Var, (byte) 6);
                        I.c0();
                        try {
                            vk2Var.performHapticFeedback(0, 1);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 1:
                vk2Var.invalidate();
                break;
            case 2:
                if (vk2Var.j0) {
                    vk2Var.j0 = false;
                    vk2Var.invalidate();
                    break;
                }
                break;
            case 3:
                long position = vk2Var.getPosition();
                uk2 mainPart = vk2Var.getMainPart();
                if (mainPart == null) {
                    j = 0;
                } else {
                    s5b s5bVar = mainPart.n;
                    j = s5bVar.X + ((long) (s5bVar.V * s5bVar.h0));
                }
                for (int i = 0; i < vk2Var.h.size(); i++) {
                    uk2 uk2Var4 = (uk2) vk2Var.h.get(i);
                    if (uk2Var4.n != null && (bxVar2 = uk2Var4.d) != null) {
                        long duration = bxVar2.getDuration();
                        long k2 = Utilities.k((position + j) - uk2Var4.n.X, duration, 0L);
                        if (!vk2Var.r0 || vk2Var.u0) {
                            float f2 = k2;
                            s5b s5bVar2 = uk2Var4.n;
                            float f3 = duration;
                            if (f2 > s5bVar2.V * f3 && f2 < s5bVar2.W * f3) {
                                z = true;
                                s5b s5bVar3 = uk2Var4.n;
                                float f4 = duration;
                                k = Utilities.k(k2, (long) (s5bVar3.W * f4), (long) (s5bVar3.V * f4));
                                if (uk2Var4.d.isPlaying() != z) {
                                    bx bxVar5 = uk2Var4.d;
                                    if (z) {
                                        bxVar5.play();
                                    } else {
                                        bxVar5.pause();
                                    }
                                }
                                bx bxVar6 = uk2Var4.d;
                                if (!vk2Var.z0) {
                                    s5b s5bVar4 = uk2Var4.n;
                                    if (!s5bVar4.Y && vk2Var.r0) {
                                        f = s5bVar4.P;
                                        bxVar6.setVolume(f);
                                        if (Math.abs((uk2Var4.g >= 0 ? uk2Var4.g : uk2Var4.d.getCurrentPosition()) - k) <= 450 && uk2Var4.g < 0) {
                                            bx bxVar7 = uk2Var4.d;
                                            uk2Var4.g = k;
                                            bxVar7.seekTo(k, vk2Var.t0, new w82(uk2Var4, b2));
                                        }
                                    }
                                }
                                f = 0.0f;
                                bxVar6.setVolume(f);
                                if (Math.abs((uk2Var4.g >= 0 ? uk2Var4.g : uk2Var4.d.getCurrentPosition()) - k) <= 450) {
                                    bx bxVar72 = uk2Var4.d;
                                    uk2Var4.g = k;
                                    bxVar72.seekTo(k, vk2Var.t0, new w82(uk2Var4, b2));
                                }
                            }
                        }
                        z = false;
                        s5b s5bVar32 = uk2Var4.n;
                        float f42 = duration;
                        k = Utilities.k(k2, (long) (s5bVar32.W * f42), (long) (s5bVar32.V * f42));
                        if (uk2Var4.d.isPlaying() != z) {
                        }
                        bx bxVar62 = uk2Var4.d;
                        if (!vk2Var.z0) {
                        }
                        f = 0.0f;
                        bxVar62.setVolume(f);
                        if (Math.abs((uk2Var4.g >= 0 ? uk2Var4.g : uk2Var4.d.getCurrentPosition()) - k) <= 450) {
                        }
                    }
                }
                sze szeVar = vk2Var.v0;
                if (szeVar != null) {
                    szeVar.setProgress(position);
                }
                ro8 ro8Var = vk2Var.w0;
                if (ro8Var != null) {
                    ro8Var.w(true);
                    vk2Var.w0.y(true);
                }
                if (vk2Var.r0 && vk2Var.u0) {
                    pm.i3(vk2Var.A0, (long) (1000.0f / pm.r));
                    break;
                }
                break;
            case 4:
                uk2 uk2Var5 = vk2Var.n0;
                if (uk2Var5 != null) {
                    uk2Var5.a(null);
                    vk2Var.q();
                    vk2Var.invalidate();
                    Runnable runnable2 = vk2Var.q0;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 5:
                uk2 uk2Var6 = vk2Var.n0;
                if (uk2Var6 != null && vk2Var.h.indexOf(uk2Var6) >= 0) {
                    mk2 mk2Var2 = vk2Var.f;
                    int indexOf = mk2Var2.e.indexOf(uk2Var6.h);
                    ArrayList arrayList = mk2Var2.e;
                    if (indexOf >= 0 && indexOf < arrayList.size()) {
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        arrayList2.remove(indexOf);
                        StringBuilder sb = new StringBuilder();
                        int i2 = 0;
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            lk2 lk2Var = (lk2) arrayList2.get(i3);
                            if (lk2Var.c != i2) {
                                sb.append("/");
                                i2 = lk2Var.c;
                            }
                            sb.append(".");
                        }
                        mk2Var = new mk2(sb.toString());
                    }
                    if (mk2Var.e.size() <= 1) {
                        vk2Var.b();
                        vk2Var.invalidate();
                    }
                    vk2Var.o(mk2Var);
                    vk2Var.j0 = true;
                    vk2Var.q();
                    vk2Var.invalidate();
                    Runnable runnable3 = vk2Var.q0;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                    e9b e9bVar = ((t8b) vk2Var).B0;
                    e9bVar.M0.a(false, true);
                    int size = mk2Var.e.size();
                    rk2 rk2Var = e9bVar.K0;
                    if (size > 1) {
                        e9bVar.D0 = mk2Var;
                        rk2Var.a(new nk2(mk2Var, false), true);
                        e9bVar.K0.b(true, true);
                    } else {
                        rk2Var.b(false, true);
                    }
                    e9bVar.m0(true);
                    av4 av4Var = e9bVar.Q0;
                    if (av4Var != null) {
                        av4Var.setMultipleOnClick(e9bVar.E0.i());
                        e9bVar.Q0.setMaxCount(Math.min(10, mk2.b() - e9bVar.E0.getFilledCount()));
                        break;
                    }
                }
                break;
            default:
                uk2 uk2Var7 = vk2Var.n0;
                if (uk2Var7 != null && (bxVar3 = uk2Var7.d) != null) {
                    bxVar3.setVolume(0.0f);
                    break;
                }
                break;
        }
    }
}
