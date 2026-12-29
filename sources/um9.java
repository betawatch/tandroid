// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class um9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ um9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((xm9) obj).d.a(Boolean.TRUE);
                break;
            case 1:
                ubf ubfVar = ((ubf[]) obj)[0];
                if (ubfVar != null) {
                    ubfVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 2:
                nm.J3(((qo9) obj).Y1.d);
                break;
            case 3:
                ((wo9) obj).invalidate();
                break;
            case 4:
                sve sveVar = (sve) obj;
                sveVar.d = null;
                sveVar.e = null;
                sveVar.f = null;
                sveVar.g = null;
                sveVar.g(null);
                break;
            case 5:
                ((nq9) obj).invalidateSelf();
                break;
            case 6:
                ((uq9) obj).c();
                break;
            case 7:
                pt9 pt9Var = (pt9) obj;
                xu9 xu9Var = pt9Var.e;
                if (xu9Var == null || !xu9Var.G()) {
                    pt9Var.w.k0();
                    break;
                }
                break;
            case 8:
                View view = ((vt9) obj).b0;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 9:
                View view2 = ((wt9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 10:
                id2 id2Var = ((xu9) obj).F;
                if (id2Var != null) {
                    id2Var.n();
                    break;
                }
                break;
            case 11:
                wu9 wu9Var = (wu9) obj;
                wu9Var.N = null;
                if (wu9Var.U == null) {
                    if (wu9Var.Q != null) {
                        wu9Var.O = true;
                        View view3 = wu9Var.W;
                        if (view3 != null) {
                            try {
                                view3.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                        }
                        wu9Var.g(wu9Var.Q, true);
                        ld6 ld6Var = wu9Var.M;
                        if (ld6Var != null) {
                            ld6Var.e(true);
                            break;
                        }
                    }
                } else {
                    wu9Var.O = true;
                    View view4 = wu9Var.W;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    wt9 wt9Var = wu9Var.U;
                    xu9 xu9Var2 = wu9Var.a;
                    pd2 pd2Var = xu9Var2.E;
                    id2 id2Var2 = xu9Var2.F;
                    wt9Var.getClass();
                    if (pd2Var != null && id2Var2 != null) {
                        id2Var2.j0(pd2Var, wt9Var.b);
                        break;
                    }
                }
                break;
            case 12:
                ew9 ew9Var = (ew9) obj;
                if (ew9Var.k0 && ew9Var.l0() != ew9Var.o0) {
                    ew9Var.r0("on screen, settled after start", true);
                    break;
                }
                break;
            case 13:
                ((ul3) obj).invalidate();
                break;
            case 14:
                h1f h1fVar = ((h1f[]) obj)[0];
                if (h1fVar != null) {
                    h1fVar.b();
                    break;
                }
                break;
            case 15:
                nd1 nd1Var = (nd1) obj;
                if (nd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) nd1Var.getParent()).removeView(nd1Var);
                    break;
                }
                break;
            case 16:
                ((e0a) obj).a.C(false);
                break;
            case 17:
                g0a g0aVar = (g0a) ((xa8) obj).b;
                if (!g0aVar.w && g0aVar.Y != null) {
                    ug4.b("[LivePlayer] stream asks to rejoin");
                    g0aVar.a0 = true;
                    g0aVar.n();
                    break;
                }
                break;
            case 18:
                m0a m0aVar = (m0a) ((h39) obj).b;
                if (!m0aVar.w && m0aVar.R != null) {
                    ug4.b("[LivePlayer] stream asks to rejoin");
                    m0aVar.K();
                    break;
                }
                break;
            case 19:
                yg6 yg6Var = ((l0a) obj).a.b0;
                if (yg6Var != null) {
                    yg6Var.run();
                    break;
                }
                break;
            case 20:
                h1a h1aVar = ((e1a) obj).h;
                po8 po8Var = h1aVar.a;
                if (po8Var != null) {
                    po8Var.e();
                }
                g1a g1aVar = h1aVar.f;
                if (g1aVar != null) {
                    g1aVar.a();
                    break;
                }
                break;
            case 21:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.m0();
                break;
            case 22:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
            case 23:
                nk5 nk5Var = (nk5) obj;
                nk5Var.dismiss();
                f21.u(nk5Var.getContext(), fj6.M0(2131746149, null));
                break;
            case 24:
                ((c6a) obj).invalidateSelf();
                break;
            case 25:
                ((m6a) obj).f.setVisibility(8);
                break;
            case 26:
                ((im3) obj).r();
                break;
            case 27:
                t7a t7aVar = (t7a) obj;
                ArrayList arrayList = t7aVar.f;
                if (!arrayList.isEmpty()) {
                    t7aVar.getMessagesController().c4(arrayList, null, null, false, 0);
                    arrayList.clear();
                    break;
                }
                break;
            case 28:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((wa8) obj).c;
                Runnable runnable = secretMediaViewer.q0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.q0 = null;
                    break;
                }
                break;
            default:
                i8a i8aVar = (i8a) ((v87) obj).b;
                i8aVar.U = true;
                i8aVar.R.invalidate();
                i8aVar.c.invalidate();
                break;
        }
    }
}
