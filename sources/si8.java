// default package

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;
    public final /* synthetic */ zl8 c;

    public /* synthetic */ si8(PhotoViewer photoViewer, zl8 zl8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = zl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dqa dqaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        zl8 zl8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.i0.setImageBitmap(null);
                if (zl8Var != null && !bm.R1() && (dqaVar = zl8Var.m) != null) {
                    dqaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.h0.getParent() != null) {
                        ((WindowManager) photoViewer.E.getSystemService("window")).removeView(photoViewer.h0);
                        photoViewer.a1();
                        break;
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                photoViewer.o4 = null;
                photoViewer.f0.setLayerType(0, null);
                photoViewer.m4 = (byte) 0;
                photoViewer.H0();
                photoViewer.c1(zl8Var);
                MediaController.y().D0();
                if (photoViewer.C7 && !photoViewer.D7 && (abstractList = photoViewer.g7) != null && !(abstractList instanceof cy4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof uu6) {
                            ((uu6) obj).g();
                        }
                    }
                    break;
                }
                break;
            default:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                photoViewer.o4 = null;
                ul8 ul8Var = photoViewer.f0;
                if (ul8Var != null) {
                    ul8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.c1(zl8Var);
                    photoViewer.f0.setScaleX(1.0f);
                    photoViewer.f0.setScaleY(1.0f);
                    MediaController.y().D0();
                    if (photoViewer.C7 && !photoViewer.D7 && (abstractList2 = photoViewer.g7) != null && !(abstractList2 instanceof cy4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof uu6) {
                                ((uu6) obj2).g();
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
