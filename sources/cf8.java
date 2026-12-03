// default package

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;
    public final /* synthetic */ ii8 c;

    public /* synthetic */ cf8(PhotoViewer photoViewer, ii8 ii8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = ii8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hma hmaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        ii8 ii8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.i0.setImageBitmap(null);
                if (ii8Var != null && !ol.P1() && (hmaVar = ii8Var.m) != null) {
                    hmaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.h0.getParent() != null) {
                        ((WindowManager) photoViewer.E.getSystemService("window")).removeView(photoViewer.h0);
                        photoViewer.a1();
                        break;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                photoViewer.o4 = null;
                photoViewer.f0.setLayerType(0, null);
                photoViewer.m4 = (byte) 0;
                photoViewer.H0();
                photoViewer.c1(ii8Var);
                MediaController.y().I0();
                if (photoViewer.B7 && !photoViewer.C7 && (abstractList = photoViewer.g7) != null && !(abstractList instanceof tw4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof ls6) {
                            ((ls6) obj).g();
                        }
                    }
                    break;
                }
                break;
            default:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer.o4 = null;
                di8 di8Var = photoViewer.f0;
                if (di8Var != null) {
                    di8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.c1(ii8Var);
                    photoViewer.f0.setScaleX(1.0f);
                    photoViewer.f0.setScaleY(1.0f);
                    MediaController.y().I0();
                    if (photoViewer.B7 && !photoViewer.C7 && (abstractList2 = photoViewer.g7) != null && !(abstractList2 instanceof tw4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof ls6) {
                                ((ls6) obj2).g();
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
