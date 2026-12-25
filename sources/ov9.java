// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ov9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ov9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pv9) obj).invalidate();
                break;
            case 1:
                ehc ehcVar = (ehc) obj;
                ehcVar.d = null;
                ehcVar.e = null;
                ehcVar.f = null;
                ehcVar.g = null;
                ehcVar.g(null);
                break;
            case 2:
                ((hx9) obj).invalidateSelf();
                break;
            case 3:
                ((ox9) obj).c();
                break;
            case 4:
                k0a k0aVar = (k0a) obj;
                s1a s1aVar = k0aVar.e;
                if (s1aVar == null || !s1aVar.G()) {
                    k0aVar.w.k0();
                    break;
                }
                break;
            case 5:
                View view = ((q0a) obj).b0;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 6:
                View view2 = ((r0a) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 7:
                wf2 wf2Var = ((s1a) obj).F;
                if (wf2Var != null) {
                    wf2Var.j();
                    break;
                }
                break;
            case 8:
                r1a r1aVar = (r1a) obj;
                r1aVar.N = null;
                if (r1aVar.U == null) {
                    if (r1aVar.Q != null) {
                        r1aVar.O = true;
                        View view3 = r1aVar.W;
                        if (view3 != null) {
                            try {
                                view3.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                        }
                        r1aVar.g(r1aVar.Q, true);
                        qj6 qj6Var = r1aVar.M;
                        if (qj6Var != null) {
                            qj6Var.e(true);
                            break;
                        }
                    }
                } else {
                    r1aVar.O = true;
                    View view4 = r1aVar.W;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    r0a r0aVar = r1aVar.U;
                    s1a s1aVar2 = r1aVar.a;
                    dg2 dg2Var = s1aVar2.E;
                    wf2 wf2Var2 = s1aVar2.F;
                    r0aVar.getClass();
                    if (dg2Var != null && wf2Var2 != null) {
                        wf2Var2.i0(dg2Var, r0aVar.b);
                        break;
                    }
                }
                break;
            case 9:
                y2a y2aVar = (y2a) obj;
                if (y2aVar.k0 && y2aVar.l0() != y2aVar.o0) {
                    y2aVar.r0("on screen, settled after start", true);
                    break;
                }
                break;
            case 10:
                ((wo3) obj).invalidate();
                break;
            case 11:
                qmc qmcVar = ((qmc[]) obj)[0];
                if (qmcVar != null) {
                    qmcVar.b();
                    break;
                }
                break;
            case 12:
                ze1 ze1Var = (ze1) obj;
                if (ze1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ze1Var.getParent()).removeView(ze1Var);
                    break;
                }
                break;
            case 13:
                ((b7a) obj).a.C(false);
                break;
            case 14:
                e7a e7aVar = ((d7a) obj).a;
                if (!e7aVar.w && e7aVar.Y != null) {
                    rk4.b("[LivePlayer] stream asks to rejoin");
                    e7aVar.a0 = true;
                    e7aVar.n();
                    break;
                }
                break;
            case 15:
                l7a l7aVar = ((j7a) obj).a;
                if (!l7aVar.w && l7aVar.R != null) {
                    rk4.b("[LivePlayer] stream asks to rejoin");
                    l7aVar.K();
                    break;
                }
                break;
            case 16:
                en6 en6Var = ((k7a) obj).a.b0;
                if (en6Var != null) {
                    en6Var.run();
                    break;
                }
                break;
            case 17:
                j8a j8aVar = ((g8a) obj).h;
                lu8 lu8Var = j8aVar.a;
                if (lu8Var != null) {
                    lu8Var.e();
                }
                i8a i8aVar = j8aVar.f;
                if (i8aVar != null) {
                    i8aVar.a();
                    break;
                }
                break;
            case 18:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.l0();
                break;
            case 19:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
            case 20:
                eq5 eq5Var = (eq5) obj;
                eq5Var.dismiss();
                k31.u(eq5Var.getContext(), uo6.M0(2131746182, null));
                break;
            case 21:
                ((jda) obj).invalidateSelf();
                break;
            case 22:
                ((uda) obj).f.setVisibility(8);
                break;
            case 23:
                ((lp3) obj).q();
                break;
            case 24:
                bfa bfaVar = (bfa) obj;
                ArrayList arrayList = bfaVar.f;
                if (!arrayList.isEmpty()) {
                    bfaVar.getMessagesController().d4(arrayList, null, null, false, 0);
                    arrayList.clear();
                    break;
                }
                break;
            case 25:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((fg8) obj).c;
                Runnable runnable = secretMediaViewer.q0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.q0 = null;
                    break;
                }
                break;
            case 26:
                qfa qfaVar = (qfa) ((dv8) obj).b;
                qfaVar.U = true;
                qfaVar.R.invalidate();
                qfaVar.c.invalidate();
                break;
            case 27:
                ((tfa) obj).k();
                break;
            case 28:
                dg2 dg2Var2 = ((gga) obj).n;
                if (dg2Var2 != null) {
                    dg2Var2.invalidate();
                    break;
                }
                break;
            default:
                lga lgaVar = (lga) obj;
                lgaVar.q = false;
                lgaVar.b.run();
                break;
        }
    }
}
