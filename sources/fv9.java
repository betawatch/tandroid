// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fv9(Object obj, byte b) {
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
                gv9 gv9Var = (gv9) obj;
                if (gv9Var.h0 && gv9Var.l0() != gv9Var.l0) {
                    gv9Var.r0("on screen, settled after start", true);
                    break;
                }
                break;
            case 1:
                ((fl3) obj).invalidate();
                break;
            case 2:
                kd1 kd1Var = (kd1) obj;
                if (kd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kd1Var.getParent()).removeView(kd1Var);
                    break;
                }
                break;
            case 3:
                r rVar = (r) ((ul4) obj).b;
                rVar.s0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                zf4.b(sb.toString());
                rVar.n(true);
                rVar.q();
                break;
            case 4:
                ((vy9) obj).a.C(false);
                break;
            case 5:
                yy9 yy9Var = ((xy9) obj).a;
                if (!yy9Var.w && yy9Var.V != null) {
                    zf4.b("[LivePlayer] stream asks to rejoin");
                    yy9Var.X = true;
                    yy9Var.n();
                    break;
                }
                break;
            case 6:
                fz9 fz9Var = ((dz9) obj).a;
                if (!fz9Var.w && fz9Var.O != null) {
                    zf4.b("[LivePlayer] stream asks to rejoin");
                    fz9Var.K();
                    break;
                }
                break;
            case 7:
                pg6 pg6Var = ((ez9) obj).a.Y;
                if (pg6Var != null) {
                    pg6Var.run();
                    break;
                }
                break;
            case 8:
                d0a d0aVar = ((a0a) obj).h;
                dn8 dn8Var = d0aVar.a;
                if (dn8Var != null) {
                    dn8Var.e();
                }
                c0a c0aVar = d0aVar.f;
                if (c0aVar != null) {
                    c0aVar.a();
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
                ek5 ek5Var = (ek5) obj;
                ek5Var.dismiss();
                v11.u(ek5Var.getContext(), fi6.M0(2131746260, null));
                break;
            case 12:
                u4a u4aVar = (u4a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = u4aVar.d;
                uf4.H(i).z(arrayList);
                uf4.H(i).R(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    uf4.H(i);
                    if (uf4.O(((xa7) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((xa7) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    uf4.H(i);
                    if (!uf4.O(((xa7) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((xa7) arrayList2.get(i3));
                    }
                }
                bm.f3(new aq9((Object) u4aVar, (Object) arrayList3, (Object) arrayList4, (byte) 13));
                break;
            case 13:
                ((x4a) obj).invalidateSelf();
                break;
            case 14:
                ((i5a) obj).f.setVisibility(8);
                break;
            case 15:
                ((ul3) obj).q();
                break;
            case 16:
                p6a p6aVar = (p6a) obj;
                ArrayList arrayList5 = p6aVar.f;
                if (!arrayList5.isEmpty()) {
                    p6aVar.getMessagesController().Y3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    break;
                }
                break;
            case 17:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((w88) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    break;
                }
                break;
            case 18:
                d7a d7aVar = (d7a) ((fv8) obj).b;
                d7aVar.R = true;
                d7aVar.O.invalidate();
                d7aVar.c.invalidate();
                break;
            case 19:
                ((g7a) obj).k();
                break;
            case 20:
                yd2 yd2Var = ((s7a) obj).n;
                if (yd2Var != null) {
                    yd2Var.invalidate();
                    break;
                }
                break;
            case 21:
                x7a x7aVar = (x7a) obj;
                x7aVar.q = false;
                x7aVar.b.run();
                break;
            case 22:
                bm.S3(((z8a) obj).c, true, true);
                break;
            case 23:
                kjc kjcVar = ((xaa) obj).Z1;
                if (kjcVar != null) {
                    kjcVar.O(true);
                    break;
                }
                break;
            case 24:
                ((qaa) obj).a();
                break;
            case 25:
                ((qba) obj).f();
                break;
            case 26:
                new ot8(((qca) obj).d.L.f, 14, false).show();
                break;
            case 27:
                int i4 = uca.c0;
                new ot8(((uca) obj).L.f, 14, false).show();
                break;
            case 28:
                bm.H3(((cda) obj).i1);
                break;
            default:
                bm.f3((lea) obj);
                break;
        }
    }
}
