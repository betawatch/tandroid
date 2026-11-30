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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j99(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02aa  */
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
                ((kx1) obj).a();
                break;
            case 1:
                l99 l99Var = (l99) obj;
                jjc jjcVar = l99Var.n;
                if (jjcVar != null) {
                    boolean c0 = jjcVar.c0();
                    float S = l99Var.n.S() / l99Var.n.U();
                    float f = l99Var.s;
                    if (S < f) {
                        l99Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > l99Var.w || (l99Var.d0 && !c0 && l99Var.x && l99Var.n.S() >= l99Var.n.U() - 50)) {
                        l99Var.setPlaying(false);
                        if (z) {
                            hl.e3(l99Var.y, 16L);
                        }
                        if (l99Var.d0) {
                            l99Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (l99Var.d0) {
                    }
                }
                l99Var.invalidate();
                break;
            case 2:
                ra9 ra9Var = (ra9) obj;
                ra9Var.U1 = null;
                ra9Var.T1 = null;
                hf0 hf0Var = ra9Var.C1;
                if (hf0Var != null) {
                    Drawable current = hf0Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                hf0 hf0Var2 = ra9Var.C1;
                if (hf0Var2 != null && hf0Var2.isStateful()) {
                    ra9Var.C1.setState(StateSet.NOTHING);
                    break;
                }
                break;
            case 3:
                ((ce9) ((wk7) obj).b).E.a.o();
                break;
            case 4:
                ((vg9) obj).d.a(Boolean.TRUE);
                break;
            case 5:
                hl.F3(((mi9) obj).Z1.d);
                break;
            case 6:
                ((ti9) obj).invalidate();
                break;
            case 7:
                m1c m1cVar = (m1c) obj;
                m1cVar.c = null;
                m1cVar.d = null;
                m1cVar.e = null;
                m1cVar.f = null;
                m1cVar.c(null);
                break;
            case 8:
                ((kk9) obj).invalidateSelf();
                break;
            case 9:
                ((rk9) obj).c();
                break;
            case 10:
                on9 on9Var = (on9) obj;
                wo9 wo9Var = on9Var.e;
                if (wo9Var == null || !wo9Var.G()) {
                    on9Var.w.k0();
                    break;
                }
                break;
            case 11:
                View view = ((un9) obj).Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 12:
                View view2 = ((vn9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 13:
                zb2 zb2Var = ((wo9) obj).F;
                if (zb2Var != null) {
                    zb2Var.i();
                    break;
                }
                break;
            case 14:
                vo9 vo9Var = (vo9) obj;
                vo9Var.K = null;
                if (vo9Var.R != null) {
                    vo9Var.L = true;
                    View view3 = vo9Var.T;
                    if (view3 != null) {
                        try {
                            view3.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    vn9 vn9Var = vo9Var.R;
                    wo9 wo9Var2 = vo9Var.a;
                    fc2 fc2Var = wo9Var2.E;
                    zb2 zb2Var2 = wo9Var2.F;
                    vn9Var.getClass();
                    if (fc2Var != null && zb2Var2 != null) {
                        zb2Var2.l0(fc2Var, vn9Var.b);
                        break;
                    }
                } else if (vo9Var.N != null) {
                    vo9Var.L = true;
                    View view4 = vo9Var.T;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    vo9Var.g(vo9Var.N, true);
                    s86 s86Var = vo9Var.J;
                    if (s86Var != null) {
                        s86Var.e(true);
                        break;
                    }
                }
                break;
            case 15:
                dq9 dq9Var = (dq9) obj;
                if (dq9Var.h0 && dq9Var.l0() != dq9Var.l0) {
                    dq9Var.r0("on screen, settled after start", true);
                    break;
                }
                break;
            case 16:
                ((xi3) obj).invalidate();
                break;
            case 17:
                zb1 zb1Var = (zb1) obj;
                if (zb1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) zb1Var.getParent()).removeView(zb1Var);
                    break;
                }
                break;
            case 18:
                r rVar = (r) ((bj4) obj).b;
                rVar.s0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                ed4.b(sb.toString());
                rVar.n(true);
                rVar.q();
                break;
            case 19:
                ((rt9) obj).a.C(false);
                break;
            case 20:
                ut9 ut9Var = ((tt9) obj).a;
                if (!ut9Var.w && ut9Var.V != null) {
                    ed4.b("[LivePlayer] stream asks to rejoin");
                    ut9Var.X = true;
                    ut9Var.n();
                    break;
                }
                break;
            case 21:
                bu9 bu9Var = ((zt9) obj).a;
                if (!bu9Var.w && bu9Var.O != null) {
                    ed4.b("[LivePlayer] stream asks to rejoin");
                    bu9Var.K();
                    break;
                }
                break;
            case 22:
                hc6 hc6Var = ((au9) obj).a.Y;
                if (hc6Var != null) {
                    hc6Var.run();
                    break;
                }
                break;
            case 23:
                av9 av9Var = ((xu9) obj).h;
                wh8 wh8Var = av9Var.a;
                if (wh8Var != null) {
                    wh8Var.e();
                }
                zu9 zu9Var = av9Var.f;
                if (zu9Var != null) {
                    zu9Var.a();
                    break;
                }
                break;
            case 24:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.d0();
                break;
            case 25:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
            case 26:
                zf5 zf5Var = (zf5) obj;
                zf5Var.dismiss();
                n01.u(zf5Var.getContext(), xd6.M0(2131746337, null));
                break;
            case 27:
                rz9 rz9Var = (rz9) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = rz9Var.d;
                zc4.H(i).z(arrayList);
                zc4.H(i).Q(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    zc4.H(i);
                    if (zc4.N(((a77) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((a77) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    zc4.H(i);
                    if (!zc4.N(((a77) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((a77) arrayList2.get(i3));
                    }
                }
                hl.d3(new oq9((Object) rz9Var, (Object) arrayList3, (Object) arrayList4, (byte) 9));
                break;
            case 28:
                ((uz9) obj).invalidateSelf();
                break;
            default:
                ((g0a) obj).f.setVisibility(8);
                break;
        }
    }
}
