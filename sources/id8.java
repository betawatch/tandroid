// default package

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class id8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;
    public final /* synthetic */ ng8 c;

    public /* synthetic */ id8(PhotoViewer photoViewer, ng8 ng8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = ng8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mka mkaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        ng8 ng8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.i0.setImageBitmap(null);
                if (ng8Var != null && !hl.P1() && (mkaVar = ng8Var.m) != null) {
                    mkaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.h0.getParent() != null) {
                        ((WindowManager) photoViewer.E.getSystemService("window")).removeView(photoViewer.h0);
                        photoViewer.a1();
                        break;
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                photoViewer.o4 = null;
                photoViewer.f0.setLayerType(0, null);
                photoViewer.m4 = (byte) 0;
                photoViewer.H0();
                photoViewer.c1(ng8Var);
                MediaController.z().J0();
                if (photoViewer.B7 && !photoViewer.C7 && (abstractList = photoViewer.g7) != null && !(abstractList instanceof dv4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof uq6) {
                            ((uq6) obj).g();
                        }
                    }
                    break;
                }
                break;
            default:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer.o4 = null;
                ig8 ig8Var = photoViewer.f0;
                if (ig8Var != null) {
                    ig8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.c1(ng8Var);
                    photoViewer.f0.setScaleX(1.0f);
                    photoViewer.f0.setScaleY(1.0f);
                    MediaController.z().J0();
                    if (photoViewer.B7 && !photoViewer.C7 && (abstractList2 = photoViewer.g7) != null && !(abstractList2 instanceof dv4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof uq6) {
                                ((uq6) obj2).g();
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
