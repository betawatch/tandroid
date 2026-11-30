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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d89(Object obj, byte b) {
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
                f89 f89Var = (f89) obj;
                bic bicVar = f89Var.n;
                if (bicVar != null) {
                    boolean c0 = bicVar.c0();
                    float S = f89Var.n.S() / f89Var.n.U();
                    float f = f89Var.s;
                    if (S < f) {
                        f89Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > f89Var.w || (f89Var.d0 && !c0 && f89Var.x && f89Var.n.S() >= f89Var.n.U() - 50)) {
                        f89Var.setPlaying(false);
                        if (z) {
                            gl.e3(f89Var.y, 16L);
                        }
                        if (f89Var.d0) {
                            f89Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (f89Var.d0) {
                    }
                }
                f89Var.invalidate();
                break;
            case 2:
                l99 l99Var = (l99) obj;
                l99Var.U1 = null;
                l99Var.T1 = null;
                hf0 hf0Var = l99Var.C1;
                if (hf0Var != null) {
                    Drawable current = hf0Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                hf0 hf0Var2 = l99Var.C1;
                if (hf0Var2 != null && hf0Var2.isStateful()) {
                    l99Var.C1.setState(StateSet.NOTHING);
                    break;
                }
                break;
            case 3:
                ((vc9) ((uj7) obj).b).E.a.q();
                break;
            case 4:
                ((of9) obj).d.a(Boolean.TRUE);
                break;
            case 5:
                gl.F3(((fh9) obj).Z1.d);
                break;
            case 6:
                ((mh9) obj).invalidate();
                break;
            case 7:
                gr2 gr2Var = (gr2) obj;
                gr2Var.c = null;
                gr2Var.d = null;
                gr2Var.e = null;
                gr2Var.f = null;
                gr2Var.x(null);
                break;
            case 8:
                ((dj9) obj).invalidateSelf();
                break;
            case 9:
                ((kj9) obj).c();
                break;
            case 10:
                hm9 hm9Var = (hm9) obj;
                pn9 pn9Var = hm9Var.e;
                if (pn9Var == null || !pn9Var.G()) {
                    hm9Var.w.k0();
                    break;
                }
                break;
            case 11:
                View view = ((nm9) obj).W;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 12:
                View view2 = ((om9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 13:
                yb2 yb2Var = ((pn9) obj).F;
                if (yb2Var != null) {
                    yb2Var.i();
                    break;
                }
                break;
            case 14:
                on9 on9Var = (on9) obj;
                on9Var.K = null;
                if (on9Var.R != null) {
                    on9Var.L = true;
                    View view3 = on9Var.T;
                    if (view3 != null) {
                        try {
                            view3.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    om9 om9Var = on9Var.R;
                    pn9 pn9Var2 = on9Var.a;
                    ec2 ec2Var = pn9Var2.E;
                    yb2 yb2Var2 = pn9Var2.F;
                    om9Var.getClass();
                    if (ec2Var != null && yb2Var2 != null) {
                        yb2Var2.l0(ec2Var, om9Var.b);
                        break;
                    }
                } else if (on9Var.N != null) {
                    on9Var.L = true;
                    View view4 = on9Var.T;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    on9Var.l(on9Var.N, true);
                    p76 p76Var = on9Var.J;
                    if (p76Var != null) {
                        p76Var.e(true);
                        break;
                    }
                }
                break;
            case 15:
                vo9 vo9Var = (vo9) obj;
                if (vo9Var.f0 && vo9Var.j0() != vo9Var.j0) {
                    vo9Var.p0("on screen, settled after start", true);
                    break;
                }
                break;
            case 16:
                ((ui3) obj).invalidate();
                break;
            case 17:
                zb1 zb1Var = (zb1) obj;
                if (zb1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) zb1Var.getParent()).removeView(zb1Var);
                    break;
                }
                break;
            case 18:
                r rVar = (r) ((hk4) obj).b;
                rVar.s0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                yc4.b(sb.toString());
                rVar.n(true);
                rVar.q();
                break;
            case 19:
                ((ks9) obj).a.C(false);
                break;
            case 20:
                ns9 ns9Var = ((ms9) obj).a;
                if (!ns9Var.w && ns9Var.V != null) {
                    yc4.b("[LivePlayer] stream asks to rejoin");
                    ns9Var.X = true;
                    ns9Var.n();
                    break;
                }
                break;
            case 21:
                us9 us9Var = ((ss9) obj).a;
                if (!us9Var.w && us9Var.O != null) {
                    yc4.b("[LivePlayer] stream asks to rejoin");
                    us9Var.K();
                    break;
                }
                break;
            case 22:
                cb6 cb6Var = ((ts9) obj).a.Y;
                if (cb6Var != null) {
                    cb6Var.run();
                    break;
                }
                break;
            case 23:
                st9 st9Var = ((pt9) obj).h;
                og8 og8Var = st9Var.a;
                if (og8Var != null) {
                    og8Var.e();
                }
                rt9 rt9Var = st9Var.f;
                if (rt9Var != null) {
                    rt9Var.a();
                    break;
                }
                break;
            case 24:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.c0();
                break;
            case 25:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
            case 26:
                ve5 ve5Var = (ve5) obj;
                ve5Var.dismiss();
                n01.u(ve5Var.getContext(), sc6.M0(2131746337, null));
                break;
            case 27:
                ky9 ky9Var = (ky9) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = ky9Var.d;
                tc4.H(i).z(arrayList);
                tc4.H(i).Q(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    tc4.H(i);
                    if (tc4.N(((y57) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((y57) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    tc4.H(i);
                    if (!tc4.N(((y57) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((y57) arrayList2.get(i3));
                    }
                }
                gl.d3(new hp9((Object) ky9Var, (Object) arrayList3, (Object) arrayList4, (byte) 9));
                break;
            case 28:
                ((ny9) obj).invalidateSelf();
                break;
            default:
                ((zy9) obj).f.setVisibility(8);
                break;
        }
    }
}
