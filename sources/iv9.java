// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iv9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jv9 jv9Var = (jv9) obj;
                if (jv9Var.h0 && jv9Var.l0() != jv9Var.l0) {
                    jv9Var.r0("on screen, settled after start", true);
                    break;
                }
                break;
            case 1:
                ((gl3) obj).invalidate();
                break;
            case 2:
                kd1 kd1Var = (kd1) obj;
                if (kd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kd1Var.getParent()).removeView(kd1Var);
                    break;
                }
                break;
            case 3:
                r rVar = (r) ((wl4) obj).b;
                rVar.s0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                bg4.b(sb.toString());
                rVar.n(true);
                rVar.q();
                break;
            case 4:
                ((yy9) obj).a.C(false);
                break;
            case 5:
                bz9 bz9Var = ((az9) obj).a;
                if (!bz9Var.w && bz9Var.V != null) {
                    bg4.b("[LivePlayer] stream asks to rejoin");
                    bz9Var.X = true;
                    bz9Var.n();
                    break;
                }
                break;
            case 6:
                iz9 iz9Var = ((gz9) obj).a;
                if (!iz9Var.w && iz9Var.O != null) {
                    bg4.b("[LivePlayer] stream asks to rejoin");
                    iz9Var.K();
                    break;
                }
                break;
            case 7:
                rg6 rg6Var = ((hz9) obj).a.Y;
                if (rg6Var != null) {
                    rg6Var.run();
                    break;
                }
                break;
            case 8:
                g0a g0aVar = ((d0a) obj).h;
                gn8 gn8Var = g0aVar.a;
                if (gn8Var != null) {
                    gn8Var.e();
                }
                f0a f0aVar = g0aVar.f;
                if (f0aVar != null) {
                    f0aVar.a();
                    break;
                }
                break;
            case 9:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.f0();
                break;
            case 10:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
            case 11:
                gk5 gk5Var = (gk5) obj;
                gk5Var.dismiss();
                v11.u(gk5Var.getContext(), hi6.M0(2131746260, null));
                break;
            case 12:
                x4a x4aVar = (x4a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = x4aVar.d;
                wf4.H(i).z(arrayList);
                wf4.H(i).R(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wf4.H(i);
                    if (wf4.O(((ab7) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((ab7) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    wf4.H(i);
                    if (!wf4.O(((ab7) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((ab7) arrayList2.get(i3));
                    }
                }
                bm.f3(new eq9((Object) x4aVar, (Object) arrayList3, (Object) arrayList4, (byte) 13));
                break;
            case 13:
                ((a5a) obj).invalidateSelf();
                break;
            case 14:
                ((l5a) obj).f.setVisibility(8);
                break;
            case 15:
                ((vl3) obj).q();
                break;
            case 16:
                s6a s6aVar = (s6a) obj;
                ArrayList arrayList5 = s6aVar.f;
                if (!arrayList5.isEmpty()) {
                    s6aVar.getMessagesController().Y3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    break;
                }
                break;
            case 17:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((z88) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    break;
                }
                break;
            case 18:
                g7a g7aVar = (g7a) ((iv8) obj).b;
                g7aVar.R = true;
                g7aVar.O.invalidate();
                g7aVar.c.invalidate();
                break;
            case 19:
                ((j7a) obj).k();
                break;
            case 20:
                yd2 yd2Var = ((v7a) obj).n;
                if (yd2Var != null) {
                    yd2Var.invalidate();
                    break;
                }
                break;
            case 21:
                a8a a8aVar = (a8a) obj;
                a8aVar.q = false;
                a8aVar.b.run();
                break;
            case 22:
                bm.S3(((c9a) obj).c, true, true);
                break;
            case 23:
                rjc rjcVar = ((aba) obj).Z1;
                if (rjcVar != null) {
                    rjcVar.O(true);
                    break;
                }
                break;
            case 24:
                ((taa) obj).a();
                break;
            case 25:
                ((tba) obj).f();
                break;
            case 26:
                new rt8(((tca) obj).d.L.f, 14, false).show();
                break;
            case 27:
                int i4 = xca.c0;
                new rt8(((xca) obj).L.f, 14, false).show();
                break;
            case 28:
                bm.H3(((fda) obj).i1);
                break;
            default:
                bm.f3((oea) obj);
                break;
        }
    }
}
