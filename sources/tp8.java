// default package

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;
    public final /* synthetic */ zs8 c;

    public /* synthetic */ tp8(PhotoViewer photoViewer, zs8 zs8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = zs8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jya jyaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        zs8 zs8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.l0.setImageBitmap(null);
                if (zs8Var != null && !an.S1() && (jyaVar = zs8Var.m) != null) {
                    jyaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.k0.getParent() != null) {
                        ((WindowManager) photoViewer.H.getSystemService("window")).removeView(photoViewer.k0);
                        photoViewer.b1();
                        break;
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                photoViewer.r4 = null;
                photoViewer.i0.setLayerType(0, null);
                photoViewer.p4 = (byte) 0;
                photoViewer.I0();
                photoViewer.d1(zs8Var);
                MediaController.x().D0();
                if (photoViewer.F7 && !photoViewer.G7 && (abstractList = photoViewer.j7) != null && !(abstractList instanceof c35)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof f17) {
                            ((f17) obj).g();
                        }
                    }
                    break;
                }
                break;
            default:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                photoViewer.r4 = null;
                us8 us8Var = photoViewer.i0;
                if (us8Var != null) {
                    us8Var.setLayerType(0, null);
                    photoViewer.p4 = (byte) 0;
                    photoViewer.d1(zs8Var);
                    photoViewer.i0.setScaleX(1.0f);
                    photoViewer.i0.setScaleY(1.0f);
                    MediaController.x().D0();
                    if (photoViewer.F7 && !photoViewer.G7 && (abstractList2 = photoViewer.j7) != null && !(abstractList2 instanceof c35)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof f17) {
                                ((f17) obj2).g();
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
