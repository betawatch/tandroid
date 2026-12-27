// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bx9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((cx9) obj).invalidateSelf();
                break;
            case 1:
                ((jx9) obj).c();
                break;
            case 2:
                f0a f0aVar = (f0a) obj;
                n1a n1aVar = f0aVar.e;
                if (n1aVar == null || !n1aVar.G()) {
                    f0aVar.w.k0();
                    break;
                }
                break;
            case 3:
                View view = ((l0a) obj).b0;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 4:
                View view2 = ((m0a) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 5:
                of2 of2Var = ((n1a) obj).F;
                if (of2Var != null) {
                    of2Var.j();
                    break;
                }
                break;
            case 6:
                m1a m1aVar = (m1a) obj;
                m1aVar.N = null;
                if (m1aVar.U == null) {
                    if (m1aVar.Q != null) {
                        m1aVar.O = true;
                        View view3 = m1aVar.W;
                        if (view3 != null) {
                            try {
                                view3.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                        }
                        m1aVar.g(m1aVar.Q, true);
                        kj6 kj6Var = m1aVar.M;
                        if (kj6Var != null) {
                            kj6Var.e(true);
                            break;
                        }
                    }
                } else {
                    m1aVar.O = true;
                    View view4 = m1aVar.W;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    m0a m0aVar = m1aVar.U;
                    n1a n1aVar2 = m1aVar.a;
                    vf2 vf2Var = n1aVar2.E;
                    of2 of2Var2 = n1aVar2.F;
                    m0aVar.getClass();
                    if (vf2Var != null && of2Var2 != null) {
                        of2Var2.k0(vf2Var, m0aVar.b);
                        break;
                    }
                }
                break;
            case 7:
                t2a t2aVar = (t2a) obj;
                if (t2aVar.k0 && t2aVar.l0() != t2aVar.o0) {
                    t2aVar.r0("on screen, settled after start", true);
                    break;
                }
                break;
            case 8:
                ((qo3) obj).invalidate();
                break;
            case 9:
                q5e q5eVar = ((q5e[]) obj)[0];
                if (q5eVar != null) {
                    q5eVar.b();
                    break;
                }
                break;
            case 10:
                ue1 ue1Var = (ue1) obj;
                if (ue1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ue1Var.getParent()).removeView(ue1Var);
                    break;
                }
                break;
            case 11:
                ((v6a) obj).a.C(false);
                break;
            case 12:
                y6a y6aVar = ((x6a) obj).a;
                if (!y6aVar.w && y6aVar.Y != null) {
                    lk4.b("[LivePlayer] stream asks to rejoin");
                    y6aVar.a0 = true;
                    y6aVar.n();
                    break;
                }
                break;
            case 13:
                f7a f7aVar = ((d7a) obj).a;
                if (!f7aVar.w && f7aVar.R != null) {
                    lk4.b("[LivePlayer] stream asks to rejoin");
                    f7aVar.K();
                    break;
                }
                break;
            case 14:
                ym6 ym6Var = ((e7a) obj).a.b0;
                if (ym6Var != null) {
                    ym6Var.run();
                    break;
                }
                break;
            case 15:
                d8a d8aVar = ((a8a) obj).h;
                hu8 hu8Var = d8aVar.a;
                if (hu8Var != null) {
                    hu8Var.e();
                }
                c8a c8aVar = d8aVar.f;
                if (c8aVar != null) {
                    c8aVar.a();
                    break;
                }
                break;
            case 16:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.m0();
                break;
            case 17:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
            case 18:
                xp5 xp5Var = (xp5) obj;
                xp5Var.dismiss();
                f31.u(xp5Var.getContext(), oo6.M0(2131746182, null));
                break;
            case 19:
                ((cda) obj).invalidateSelf();
                break;
            case 20:
                ((nda) obj).f.setVisibility(8);
                break;
            case 21:
                ((fp3) obj).q();
                break;
            case 22:
                uea ueaVar = (uea) obj;
                ArrayList arrayList = ueaVar.f;
                if (!arrayList.isEmpty()) {
                    ueaVar.getMessagesController().e4(arrayList, null, null, false, 0);
                    arrayList.clear();
                    break;
                }
                break;
            case 23:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((ag8) obj).c;
                Runnable runnable = secretMediaViewer.q0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.q0 = null;
                    break;
                }
                break;
            case 24:
                jfa jfaVar = (jfa) ((d79) obj).b;
                jfaVar.U = true;
                jfaVar.R.invalidate();
                jfaVar.c.invalidate();
                break;
            case 25:
                ((mfa) obj).k();
                break;
            case 26:
                vf2 vf2Var2 = ((zfa) obj).n;
                if (vf2Var2 != null) {
                    vf2Var2.invalidate();
                    break;
                }
                break;
            case 27:
                ega egaVar = (ega) obj;
                egaVar.q = false;
                egaVar.b.run();
                break;
            case 28:
                an.U3(((hha) obj).c, true, true);
                break;
            default:
                kce kceVar = ((fja) obj).c2;
                if (kceVar != null) {
                    kceVar.O(true);
                    break;
                }
                break;
        }
    }
}
