// default package

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.webrtc.ScreenCapturerAndroid;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x029f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                k89 k89Var = (k89) ((cz0) obj).q;
                k89Var.R = System.currentTimeMillis();
                k89Var.S = 0L;
                k89Var.s0 = true;
                ((sdb) k89Var.a).a.K0.a(0L, true);
                k89Var.invalidate();
                break;
            case 1:
                ((iy1) obj).a();
                break;
            case 2:
                m89 m89Var = (m89) obj;
                mic micVar = m89Var.n;
                if (micVar != null) {
                    boolean c0 = micVar.c0();
                    float S = m89Var.n.S() / m89Var.n.U();
                    float f = m89Var.s;
                    if (S < f) {
                        m89Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > m89Var.w || (m89Var.d0 && !c0 && m89Var.x && m89Var.n.S() >= m89Var.n.U() - 50)) {
                        m89Var.setPlaying(false);
                        if (z) {
                            hm.d3(m89Var.y, 16L);
                        }
                        if (m89Var.d0) {
                            m89Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (m89Var.d0) {
                    }
                }
                m89Var.invalidate();
                break;
            case 3:
                u99 u99Var = (u99) obj;
                u99Var.U1 = null;
                u99Var.T1 = null;
                hg0 hg0Var = u99Var.C1;
                if (hg0Var != null) {
                    Drawable current = hg0Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                hg0 hg0Var2 = u99Var.C1;
                if (hg0Var2 != null && hg0Var2.isStateful()) {
                    u99Var.C1.setState(StateSet.NOTHING);
                    break;
                }
                break;
            case 4:
                ((fd9) ((pk7) obj).b).E.a.o();
                break;
            case 5:
                ((yf9) obj).d.a(Boolean.TRUE);
                break;
            case 6:
                hm.E3(((oh9) obj).Z1.d);
                break;
            case 7:
                ((uh9) obj).invalidate();
                break;
            case 8:
                ds2 ds2Var = (ds2) obj;
                ds2Var.c = null;
                ds2Var.d = null;
                ds2Var.e = null;
                ds2Var.f = null;
                ds2Var.v(null);
                break;
            case 9:
                ((nj9) obj).invalidateSelf();
                break;
            case 10:
                ((uj9) obj).c();
                break;
            case 11:
                rm9 rm9Var = (rm9) obj;
                zn9 zn9Var = rm9Var.e;
                if (zn9Var == null || !zn9Var.G()) {
                    rm9Var.w.k0();
                    break;
                }
                break;
            case 12:
                View view = ((xm9) obj).W;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 13:
                View view2 = ((ym9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 14:
                vc2 vc2Var = ((zn9) obj).F;
                if (vc2Var != null) {
                    vc2Var.i();
                    break;
                }
                break;
            case 15:
                yn9 yn9Var = (yn9) obj;
                yn9Var.K = null;
                if (yn9Var.R != null) {
                    yn9Var.L = true;
                    View view3 = yn9Var.T;
                    if (view3 != null) {
                        try {
                            view3.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    ym9 ym9Var = yn9Var.R;
                    zn9 zn9Var2 = yn9Var.a;
                    bd2 bd2Var = zn9Var2.E;
                    vc2 vc2Var2 = zn9Var2.F;
                    ym9Var.getClass();
                    if (bd2Var != null && vc2Var2 != null) {
                        vc2Var2.l0(bd2Var, ym9Var.b);
                        break;
                    }
                } else if (yn9Var.N != null) {
                    yn9Var.L = true;
                    View view4 = yn9Var.T;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    yn9Var.l(yn9Var.N, true);
                    k86 k86Var = yn9Var.J;
                    if (k86Var != null) {
                        k86Var.e(true);
                        break;
                    }
                }
                break;
            case 16:
                fp9 fp9Var = (fp9) obj;
                if (fp9Var.f0 && fp9Var.j0() != fp9Var.j0) {
                    fp9Var.p0("on screen, settled after start", true);
                    break;
                }
                break;
            case 17:
                ((sj3) obj).invalidate();
                break;
            case 18:
                zc1 zc1Var = (zc1) obj;
                if (zc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) zc1Var.getParent()).removeView(zc1Var);
                    break;
                }
                break;
            case 19:
                r rVar = (r) ((dj4) obj).b;
                rVar.s0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                fd4.b(sb.toString());
                rVar.n(true);
                rVar.q();
                break;
            case 20:
                ((ss9) obj).a.C(false);
                break;
            case 21:
                vs9 vs9Var = ((us9) obj).a;
                if (!vs9Var.w && vs9Var.V != null) {
                    fd4.b("[LivePlayer] stream asks to rejoin");
                    vs9Var.X = true;
                    vs9Var.n();
                    break;
                }
                break;
            case 22:
                ct9 ct9Var = ((at9) obj).a;
                if (!ct9Var.w && ct9Var.O != null) {
                    fd4.b("[LivePlayer] stream asks to rejoin");
                    ct9Var.K();
                    break;
                }
                break;
            case 23:
                yb6 yb6Var = ((bt9) obj).a.Y;
                if (yb6Var != null) {
                    yb6Var.run();
                    break;
                }
                break;
            case 24:
                bu9 bu9Var = ((yt9) obj).h;
                xg8 xg8Var = bu9Var.a;
                if (xg8Var != null) {
                    xg8Var.e();
                }
                au9 au9Var = bu9Var.f;
                if (au9Var != null) {
                    au9Var.a();
                    break;
                }
                break;
            case 25:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.e0();
                break;
            case 26:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
            case 27:
                qf5 qf5Var = (qf5) obj;
                qf5Var.dismiss();
                m11.u(qf5Var.getContext(), nd6.M0(2131746313, null));
                break;
            case 28:
                sy9 sy9Var = (sy9) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = sy9Var.d;
                ad4.G(i).y(arrayList);
                ad4.G(i).P(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ad4.G(i);
                    if (ad4.M(((s67) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((s67) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ad4.G(i);
                    if (!ad4.M(((s67) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((s67) arrayList2.get(i3));
                    }
                }
                hm.c3(new cu9((Object) sy9Var, (Object) arrayList3, (Object) arrayList4, (byte) 3));
                break;
            default:
                ((vy9) obj).invalidateSelf();
                break;
        }
    }
}
