// default package

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;
    public final /* synthetic */ li8 c;

    public /* synthetic */ gf8(PhotoViewer photoViewer, li8 li8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = li8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dka dkaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        li8 li8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.l0.setImageBitmap(null);
                if (li8Var != null && !pm.S1() && (dkaVar = li8Var.m) != null) {
                    dkaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.k0.getParent() != null) {
                        ((WindowManager) photoViewer.H.getSystemService("window")).removeView(photoViewer.k0);
                        photoViewer.b1();
                        break;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                photoViewer.r4 = null;
                photoViewer.i0.setLayerType(0, null);
                photoViewer.p4 = (byte) 0;
                photoViewer.H0();
                photoViewer.d1(li8Var);
                MediaController.x().D0();
                if (photoViewer.J7 && !photoViewer.K7 && (abstractList = photoViewer.j7) != null && !(abstractList instanceof ow4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof ds6) {
                            ((ds6) obj).g();
                        }
                    }
                    break;
                }
                break;
            default:
                Drawable[] drawableArr3 = PhotoViewer.m9;
                photoViewer.r4 = null;
                gi8 gi8Var = photoViewer.i0;
                if (gi8Var != null) {
                    gi8Var.setLayerType(0, null);
                    photoViewer.p4 = (byte) 0;
                    photoViewer.d1(li8Var);
                    photoViewer.i0.setScaleX(1.0f);
                    photoViewer.i0.setScaleY(1.0f);
                    MediaController.x().D0();
                    if (photoViewer.J7 && !photoViewer.K7 && (abstractList2 = photoViewer.j7) != null && !(abstractList2 instanceof ow4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof ds6) {
                                ((ds6) obj2).g();
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
