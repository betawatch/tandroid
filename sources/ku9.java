// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ku9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ku9(Object obj, byte b) {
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
                ((tk3) obj).invalidate();
                break;
            case 1:
                hd1 hd1Var = (hd1) obj;
                if (hd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) hd1Var.getParent()).removeView(hd1Var);
                    break;
                }
                break;
            case 2:
                r rVar = (r) ((wr3) obj).b;
                rVar.s0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                mf4.b(sb.toString());
                rVar.n(true);
                rVar.q();
                break;
            case 3:
                ((zx9) obj).a.C(false);
                break;
            case 4:
                cy9 cy9Var = ((by9) obj).a;
                if (!cy9Var.w && cy9Var.V != null) {
                    mf4.b("[LivePlayer] stream asks to rejoin");
                    cy9Var.X = true;
                    cy9Var.n();
                    break;
                }
                break;
            case 5:
                jy9 jy9Var = ((hy9) obj).a;
                if (!jy9Var.w && jy9Var.O != null) {
                    mf4.b("[LivePlayer] stream asks to rejoin");
                    jy9Var.K();
                    break;
                }
                break;
            case 6:
                uf6 uf6Var = ((iy9) obj).a.Y;
                if (uf6Var != null) {
                    uf6Var.run();
                    break;
                }
                break;
            case 7:
                hz9 hz9Var = ((ez9) obj).h;
                nm8 nm8Var = hz9Var.a;
                if (nm8Var != null) {
                    nm8Var.e();
                }
                gz9 gz9Var = hz9Var.f;
                if (gz9Var != null) {
                    gz9Var.a();
                    break;
                }
                break;
            case 8:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.e0();
                break;
            case 9:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
            case 10:
                kj5 kj5Var = (kj5) obj;
                kj5Var.dismiss();
                v11.u(kj5Var.getContext(), kh6.M0(2131746284, null));
                break;
            case 11:
                y3a y3aVar = (y3a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = y3aVar.d;
                hf4.H(i).z(arrayList);
                hf4.H(i).R(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    hf4.H(i);
                    if (hf4.O(((pa7) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((pa7) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    hf4.H(i);
                    if (!hf4.O(((pa7) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((pa7) arrayList2.get(i3));
                    }
                }
                bm.f3(new zt9(y3aVar, arrayList3, arrayList4, (byte) 10));
                break;
            case 12:
                ((b4a) obj).invalidateSelf();
                break;
            case 13:
                ((m4a) obj).f.setVisibility(8);
                break;
            case 14:
                ((il3) obj).p();
                break;
            case 15:
                t5a t5aVar = (t5a) obj;
                ArrayList arrayList5 = t5aVar.f;
                if (!arrayList5.isEmpty()) {
                    t5aVar.getMessagesController().Y3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    break;
                }
                break;
            case 16:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((qj8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    break;
                }
                break;
            case 17:
                h6a h6aVar = (h6a) ((sm9) obj).b;
                h6aVar.R = true;
                h6aVar.O.invalidate();
                h6aVar.c.invalidate();
                break;
            case 18:
                ((k6a) obj).k();
                break;
            case 19:
                vd2 vd2Var = ((u6a) obj).n;
                if (vd2Var != null) {
                    vd2Var.invalidate();
                    break;
                }
                break;
            case 20:
                z6a z6aVar = (z6a) obj;
                z6aVar.q = false;
                z6aVar.b.run();
                break;
            case 21:
                bm.S3(((c8a) obj).c, true, true);
                break;
            case 22:
                bic bicVar = ((aaa) obj).Z1;
                if (bicVar != null) {
                    bicVar.O(true);
                    break;
                }
                break;
            case 23:
                ((t9a) obj).a();
                break;
            case 24:
                ((taa) obj).f();
                break;
            case 25:
                new ys8(((tba) obj).d.L.f, 14, false).show();
                break;
            case 26:
                int i4 = xba.c0;
                new ys8(((xba) obj).L.f, 14, false).show();
                break;
            case 27:
                bm.H3(((fca) obj).i1);
                break;
            case 28:
                bm.f3((oda) obj);
                break;
            default:
                ((pcb) obj).a(null);
                break;
        }
    }
}
