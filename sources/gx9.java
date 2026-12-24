// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gx9(Object obj, byte b) {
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
                hx9 hx9Var = (hx9) obj;
                if (hx9Var.h0 && hx9Var.l0() != hx9Var.l0) {
                    hx9Var.r0("on screen, settled after start", true);
                    break;
                }
                break;
            case 1:
                ((fl3) obj).invalidate();
                break;
            case 2:
                hd1 hd1Var = (hd1) obj;
                if (hd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) hd1Var.getParent()).removeView(hd1Var);
                    break;
                }
                break;
            case 3:
                r rVar = (r) ((pr4) obj).b;
                rVar.s0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                zf4.b(sb.toString());
                rVar.n(true);
                rVar.q();
                break;
            case 4:
                ((u0a) obj).a.C(false);
                break;
            case 5:
                x0a x0aVar = ((w0a) obj).a;
                if (!x0aVar.w && x0aVar.V != null) {
                    zf4.b("[LivePlayer] stream asks to rejoin");
                    x0aVar.X = true;
                    x0aVar.n();
                    break;
                }
                break;
            case 6:
                e1a e1aVar = ((c1a) obj).a;
                if (!e1aVar.w && e1aVar.O != null) {
                    zf4.b("[LivePlayer] stream asks to rejoin");
                    e1aVar.K();
                    break;
                }
                break;
            case 7:
                gh6 gh6Var = ((d1a) obj).a.Y;
                if (gh6Var != null) {
                    gh6Var.run();
                    break;
                }
                break;
            case 8:
                c2a c2aVar = ((z1a) obj).h;
                zo8 zo8Var = c2aVar.a;
                if (zo8Var != null) {
                    zo8Var.e();
                }
                b2a b2aVar = c2aVar.f;
                if (b2aVar != null) {
                    b2aVar.a();
                    break;
                }
                break;
            case 9:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.e0();
                break;
            case 10:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
            case 11:
                uk5 uk5Var = (uk5) obj;
                uk5Var.dismiss();
                s11.u(uk5Var.getContext(), wi6.M0(2131746210, null));
                break;
            case 12:
                ((z6a) obj).invalidateSelf();
                break;
            case 13:
                ((k7a) obj).f.setVisibility(8);
                break;
            case 14:
                ((ul3) obj).r();
                break;
            case 15:
                q8a q8aVar = (q8a) obj;
                ArrayList arrayList = q8aVar.f;
                if (!arrayList.isEmpty()) {
                    q8aVar.getMessagesController().a4(arrayList, null, null, false, 0);
                    arrayList.clear();
                    break;
                }
                break;
            case 16:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((sa8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    break;
                }
                break;
            case 17:
                e9a e9aVar = (e9a) ((hm8) obj).b;
                e9aVar.R = true;
                e9aVar.O.invalidate();
                e9aVar.c.invalidate();
                break;
            case 18:
                ((h9a) obj).k();
                break;
            case 19:
                yd2 yd2Var = ((t9a) obj).n;
                if (yd2Var != null) {
                    yd2Var.invalidate();
                    break;
                }
                break;
            case 20:
                y9a y9aVar = (y9a) obj;
                y9aVar.q = false;
                y9aVar.b.run();
                break;
            case 21:
                bm.T3(((aba) obj).c, true, true);
                break;
            case 22:
                jmc jmcVar = ((yca) obj).Z1;
                if (jmcVar != null) {
                    jmcVar.O(true);
                    break;
                }
                break;
            case 23:
                ((rca) obj).a();
                break;
            case 24:
                ((rda) obj).f();
                break;
            case 25:
                new lv8(((sea) obj).d.L.f, 14, false).show();
                break;
            case 26:
                int i = wea.c0;
                new lv8(((wea) obj).L.f, 14, false).show();
                break;
            case 27:
                bm.I3(((efa) obj).i1);
                break;
            case 28:
                bm.g3((qga) obj);
                break;
            default:
                ((zfb) obj).a(null);
                break;
        }
    }
}
