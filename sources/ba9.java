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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ba9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x029a  */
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
                ((ha9) obj).a();
                break;
            case 1:
                la9 la9Var = (la9) ((oy0) obj).q;
                la9Var.R = System.currentTimeMillis();
                la9Var.S = 0L;
                la9Var.s0 = true;
                ((ufb) la9Var.a).a.K0.a(0L, true);
                la9Var.invalidate();
                break;
            case 2:
                ((wx1) obj).a();
                break;
            case 3:
                na9 na9Var = (na9) obj;
                okc okcVar = na9Var.n;
                if (okcVar != null) {
                    boolean c0 = okcVar.c0();
                    float S = na9Var.n.S() / na9Var.n.U();
                    float f = na9Var.s;
                    if (S < f) {
                        na9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > na9Var.w || (na9Var.d0 && !c0 && na9Var.x && na9Var.n.S() >= na9Var.n.U() - 50)) {
                        na9Var.setPlaying(false);
                        if (z) {
                            gl.e3(na9Var.y, 16L);
                        }
                        if (na9Var.d0) {
                            na9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (na9Var.d0) {
                    }
                }
                na9Var.invalidate();
                break;
            case 4:
                tb9 tb9Var = (tb9) obj;
                tb9Var.U1 = null;
                tb9Var.T1 = null;
                rf0 rf0Var = tb9Var.C1;
                if (rf0Var != null) {
                    Drawable current = rf0Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                rf0 rf0Var2 = tb9Var.C1;
                if (rf0Var2 != null && rf0Var2.isStateful()) {
                    tb9Var.C1.setState(StateSet.NOTHING);
                    break;
                }
                break;
            case 5:
                ((gf9) ((g87) obj).b).E.a.g();
                break;
            case 6:
                ((zh9) obj).d.a(Boolean.TRUE);
                break;
            case 7:
                gl.F3(((qj9) obj).V1.d);
                break;
            case 8:
                ((wj9) obj).invalidate();
                break;
            case 9:
                t2c t2cVar = (t2c) obj;
                t2cVar.c = null;
                t2cVar.d = null;
                t2cVar.e = null;
                t2cVar.f = null;
                t2cVar.c(null);
                break;
            case 10:
                ((nl9) obj).invalidateSelf();
                break;
            case 11:
                ((ul9) obj).c();
                break;
            case 12:
                ro9 ro9Var = (ro9) obj;
                zp9 zp9Var = ro9Var.e;
                if (zp9Var == null || !zp9Var.G()) {
                    ro9Var.w.k0();
                    break;
                }
                break;
            case 13:
                View view = ((xo9) obj).Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 14:
                View view2 = ((yo9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 15:
                sc2 sc2Var = ((zp9) obj).F;
                if (sc2Var != null) {
                    sc2Var.h();
                    break;
                }
                break;
            case 16:
                yp9 yp9Var = (yp9) obj;
                yp9Var.K = null;
                if (yp9Var.R != null) {
                    yp9Var.L = true;
                    View view3 = yp9Var.T;
                    if (view3 != null) {
                        try {
                            view3.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    yo9 yo9Var = yp9Var.R;
                    zp9 zp9Var2 = yp9Var.a;
                    yc2 yc2Var = zp9Var2.E;
                    sc2 sc2Var2 = zp9Var2.F;
                    yo9Var.getClass();
                    if (yc2Var != null && sc2Var2 != null) {
                        sc2Var2.m0(yc2Var, yo9Var.b);
                        break;
                    }
                } else if (yp9Var.N != null) {
                    yp9Var.L = true;
                    View view4 = yp9Var.T;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    yp9Var.g(yp9Var.N, true);
                    q96 q96Var = yp9Var.J;
                    if (q96Var != null) {
                        q96Var.e(true);
                        break;
                    }
                }
                break;
            case 17:
                gr9 gr9Var = (gr9) obj;
                if (gr9Var.h0 && gr9Var.l0() != gr9Var.l0) {
                    gr9Var.r0("on screen, settled after start", true);
                    break;
                }
                break;
            case 18:
                ((qj3) obj).invalidate();
                break;
            case 19:
                kc1 kc1Var = (kc1) obj;
                if (kc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kc1Var.getParent()).removeView(kc1Var);
                    break;
                }
                break;
            case 20:
                r rVar = (r) ((uh4) obj).b;
                rVar.s0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                ae4.b(sb.toString());
                rVar.n(true);
                rVar.q();
                break;
            case 21:
                ((tu9) obj).a.C(false);
                break;
            case 22:
                wu9 wu9Var = ((vu9) obj).a;
                if (!wu9Var.w && wu9Var.V != null) {
                    ae4.b("[LivePlayer] stream asks to rejoin");
                    wu9Var.X = true;
                    wu9Var.n();
                    break;
                }
                break;
            case 23:
                dv9 dv9Var = ((bv9) obj).a;
                if (!dv9Var.w && dv9Var.O != null) {
                    ae4.b("[LivePlayer] stream asks to rejoin");
                    dv9Var.K();
                    break;
                }
                break;
            case 24:
                fd6 fd6Var = ((cv9) obj).a.Y;
                if (fd6Var != null) {
                    fd6Var.run();
                    break;
                }
                break;
            case 25:
                cw9 cw9Var = ((zv9) obj).h;
                aj8 aj8Var = cw9Var.a;
                if (aj8Var != null) {
                    aj8Var.e();
                }
                bw9 bw9Var = cw9Var.f;
                if (bw9Var != null) {
                    bw9Var.a();
                    break;
                }
                break;
            case 26:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.d0();
                break;
            case 27:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
            case 28:
                xg5 xg5Var = (xg5) obj;
                xg5Var.dismiss();
                y01.u(xg5Var.getContext(), ve6.M0(2131746337, null));
                break;
            default:
                t0a t0aVar = (t0a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = t0aVar.d;
                vd4.H(i).z(arrayList);
                vd4.H(i).R(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    vd4.H(i);
                    if (vd4.O(((a87) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((a87) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    vd4.H(i);
                    if (!vd4.O(((a87) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((a87) arrayList2.get(i3));
                    }
                }
                gl.d3(new os9((Object) t0aVar, (Object) arrayList3, (Object) arrayList4, (byte) 8));
                break;
        }
    }
}
