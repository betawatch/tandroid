// default package

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;
    public final /* synthetic */ pf8 c;

    public /* synthetic */ kc8(PhotoViewer photoViewer, pf8 pf8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = pf8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nja njaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        pf8 pf8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.i0.setImageBitmap(null);
                if (pf8Var != null && !hm.O1() && (njaVar = pf8Var.m) != null) {
                    njaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.h0.getParent() != null) {
                        ((WindowManager) photoViewer.E.getSystemService("window")).removeView(photoViewer.h0);
                        photoViewer.a1();
                        break;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                photoViewer.o4 = null;
                photoViewer.f0.setLayerType(0, null);
                photoViewer.m4 = (byte) 0;
                photoViewer.H0();
                photoViewer.c1(pf8Var);
                MediaController.z().J0();
                if (photoViewer.B7 && !photoViewer.C7 && (abstractList = photoViewer.g7) != null && !(abstractList instanceof dv4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof lq6) {
                            ((lq6) obj).g();
                        }
                    }
                    break;
                }
                break;
            default:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer.o4 = null;
                kf8 kf8Var = photoViewer.f0;
                if (kf8Var != null) {
                    kf8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.c1(pf8Var);
                    photoViewer.f0.setScaleX(1.0f);
                    photoViewer.f0.setScaleY(1.0f);
                    MediaController.z().J0();
                    if (photoViewer.B7 && !photoViewer.C7 && (abstractList2 = photoViewer.g7) != null && !(abstractList2 instanceof dv4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof lq6) {
                                ((lq6) obj2).g();
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
