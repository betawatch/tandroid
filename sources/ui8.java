// default package

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;
    public final /* synthetic */ bm8 c;

    public /* synthetic */ ui8(PhotoViewer photoViewer, bm8 bm8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = bm8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fqa fqaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        bm8 bm8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.i0.setImageBitmap(null);
                if (bm8Var != null && !bm.R1() && (fqaVar = bm8Var.m) != null) {
                    fqaVar.setImageBitmap(null);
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
                photoViewer.c1(bm8Var);
                MediaController.y().D0();
                if (photoViewer.C7 && !photoViewer.D7 && (abstractList = photoViewer.g7) != null && !(abstractList instanceof ey4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof wu6) {
                            ((wu6) obj).g();
                        }
                    }
                    break;
                }
                break;
            default:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                photoViewer.o4 = null;
                wl8 wl8Var = photoViewer.f0;
                if (wl8Var != null) {
                    wl8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.c1(bm8Var);
                    photoViewer.f0.setScaleX(1.0f);
                    photoViewer.f0.setScaleY(1.0f);
                    MediaController.y().D0();
                    if (photoViewer.C7 && !photoViewer.D7 && (abstractList2 = photoViewer.g7) != null && !(abstractList2 instanceof ey4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof wu6) {
                                ((wu6) obj2).g();
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
