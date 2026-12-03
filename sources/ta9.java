// default package

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.r;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.webrtc.ScreenCapturerAndroid;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ta9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0219  */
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
                ((ab9) obj).c.g3.O(true);
                break;
            case 1:
                ((za9) obj).a();
                break;
            case 2:
                db9 db9Var = (db9) ((az0) obj).q;
                db9Var.R = System.currentTimeMillis();
                db9Var.S = 0L;
                db9Var.s0 = true;
                ((ngb) db9Var.a).a.K0.a(0L, true);
                db9Var.invalidate();
                break;
            case 3:
                ((jy1) obj).a();
                break;
            case 4:
                fb9 fb9Var = (fb9) obj;
                llc llcVar = fb9Var.n;
                if (llcVar != null) {
                    boolean c0 = llcVar.c0();
                    float S = fb9Var.n.S() / fb9Var.n.U();
                    float f = fb9Var.s;
                    if (S < f) {
                        fb9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > fb9Var.w || (fb9Var.d0 && !c0 && fb9Var.x && fb9Var.n.S() >= fb9Var.n.U() - 50)) {
                        fb9Var.setPlaying(false);
                        if (z) {
                            ol.e3(fb9Var.y, 16L);
                        }
                        if (fb9Var.d0) {
                            fb9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (fb9Var.d0) {
                    }
                }
                fb9Var.invalidate();
                break;
            case 5:
                lc9 lc9Var = (lc9) obj;
                lc9Var.U1 = null;
                lc9Var.T1 = null;
                eg0 eg0Var = lc9Var.C1;
                if (eg0Var != null) {
                    Drawable current = eg0Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                eg0 eg0Var2 = lc9Var.C1;
                if (eg0Var2 != null && eg0Var2.isStateful()) {
                    lc9Var.C1.setState(StateSet.NOTHING);
                    break;
                }
                break;
            case 6:
                ((wf9) ((y87) obj).b).E.a.g();
                break;
            case 7:
                ((oi9) obj).d.a(Boolean.TRUE);
                break;
            case 8:
                ol.F3(((fk9) obj).V1.d);
                break;
            case 9:
                ((mk9) obj).invalidate();
                break;
            case 10:
                n3c n3cVar = (n3c) obj;
                n3cVar.c = null;
                n3cVar.d = null;
                n3cVar.e = null;
                n3cVar.f = null;
                n3cVar.c(null);
                break;
            case 11:
                ((dm9) obj).invalidateSelf();
                break;
            case 12:
                ((km9) obj).c();
                break;
            case 13:
                ip9 ip9Var = (ip9) obj;
                qq9 qq9Var = ip9Var.e;
                if (qq9Var == null || !qq9Var.G()) {
                    ip9Var.w.k0();
                    break;
                }
                break;
            case 14:
                View view = ((op9) obj).Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 15:
                View view2 = ((pp9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 16:
                fd2 fd2Var = ((qq9) obj).F;
                if (fd2Var != null) {
                    fd2Var.h();
                    break;
                }
                break;
            case 17:
                pq9 pq9Var = (pq9) obj;
                pq9Var.K = null;
                if (pq9Var.R == null) {
                    if (pq9Var.N != null) {
                        pq9Var.L = true;
                        View view3 = pq9Var.T;
                        if (view3 != null) {
                            try {
                                view3.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                        }
                        pq9Var.g(pq9Var.N, true);
                        ja6 ja6Var = pq9Var.J;
                        if (ja6Var != null) {
                            ja6Var.e(true);
                            break;
                        }
                    }
                } else {
                    pq9Var.L = true;
                    View view4 = pq9Var.T;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    pp9 pp9Var = pq9Var.R;
                    qq9 qq9Var2 = pq9Var.a;
                    ld2 ld2Var = qq9Var2.E;
                    fd2 fd2Var2 = qq9Var2.F;
                    pp9Var.getClass();
                    if (ld2Var != null && fd2Var2 != null) {
                        fd2Var2.l0(ld2Var, pp9Var.b);
                        break;
                    }
                }
                break;
            case 18:
                wr9 wr9Var = (wr9) obj;
                if (wr9Var.h0 && wr9Var.l0() != wr9Var.l0) {
                    wr9Var.r0("on screen, settled after start", true);
                    break;
                }
                break;
            case 19:
                ((jk3) obj).invalidate();
                break;
            case 20:
                wc1 wc1Var = (wc1) obj;
                if (wc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) wc1Var.getParent()).removeView(wc1Var);
                    break;
                }
                break;
            case 21:
                r rVar = (r) ((bo4) obj).b;
                rVar.s0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                ue4.b(sb.toString());
                rVar.n(true);
                rVar.q();
                break;
            case 22:
                ((jv9) obj).a.C(false);
                break;
            case 23:
                mv9 mv9Var = ((lv9) obj).a;
                if (!mv9Var.w && mv9Var.V != null) {
                    ue4.b("[LivePlayer] stream asks to rejoin");
                    mv9Var.X = true;
                    mv9Var.n();
                    break;
                }
                break;
            case 24:
                tv9 tv9Var = ((rv9) obj).a;
                if (!tv9Var.w && tv9Var.O != null) {
                    ue4.b("[LivePlayer] stream asks to rejoin");
                    tv9Var.K();
                    break;
                }
                break;
            case 25:
                yd6 yd6Var = ((sv9) obj).a.Y;
                if (yd6Var != null) {
                    yd6Var.run();
                    break;
                }
                break;
            case 26:
                sw9 sw9Var = ((pw9) obj).h;
                rj8 rj8Var = sw9Var.a;
                if (rj8Var != null) {
                    rj8Var.e();
                }
                rw9 rw9Var = sw9Var.f;
                if (rw9Var != null) {
                    rw9Var.a();
                    break;
                }
                break;
            case 27:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.e0();
                break;
            case 28:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
            default:
                qh5 qh5Var = (qh5) obj;
                qh5Var.dismiss();
                k11.u(qh5Var.getContext(), of6.M0(2131746332, null));
                break;
        }
    }
}
