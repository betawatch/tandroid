// default package

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;
    public final /* synthetic */ vl8 c;

    public /* synthetic */ oi8(PhotoViewer photoViewer, vl8 vl8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = vl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zpa zpaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        vl8 vl8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.i0.setImageBitmap(null);
                if (vl8Var != null && !bm.R1() && (zpaVar = vl8Var.m) != null) {
                    zpaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.h0.getParent() != null) {
                        ((WindowManager) photoViewer.E.getSystemService("window")).removeView(photoViewer.h0);
                        photoViewer.a1();
                        break;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                photoViewer.o4 = null;
                photoViewer.f0.setLayerType(0, null);
                photoViewer.m4 = (byte) 0;
                photoViewer.H0();
                photoViewer.c1(vl8Var);
                MediaController.y().D0();
                if (photoViewer.C7 && !photoViewer.D7 && (abstractList = photoViewer.g7) != null && !(abstractList instanceof zx4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof qu6) {
                            ((qu6) obj).g();
                        }
                    }
                    break;
                }
                break;
            default:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                photoViewer.o4 = null;
                ql8 ql8Var = photoViewer.f0;
                if (ql8Var != null) {
                    ql8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.c1(vl8Var);
                    photoViewer.f0.setScaleX(1.0f);
                    photoViewer.f0.setScaleY(1.0f);
                    MediaController.y().D0();
                    if (photoViewer.C7 && !photoViewer.D7 && (abstractList2 = photoViewer.g7) != null && !(abstractList2 instanceof zx4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof qu6) {
                                ((qu6) obj2).g();
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
