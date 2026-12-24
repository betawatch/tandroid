// default package

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;
    public final /* synthetic */ rn8 c;

    public /* synthetic */ jk8(PhotoViewer photoViewer, rn8 rn8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = rn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        asa asaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        rn8 rn8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.i0.setImageBitmap(null);
                if (rn8Var != null && !bm.S1() && (asaVar = rn8Var.m) != null) {
                    asaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.h0.getParent() != null) {
                        ((WindowManager) photoViewer.E.getSystemService("window")).removeView(photoViewer.h0);
                        photoViewer.b1();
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
                photoViewer.I0();
                photoViewer.d1(rn8Var);
                MediaController.y().D0();
                if (photoViewer.C7 && !photoViewer.D7 && (abstractList = photoViewer.g7) != null && !(abstractList instanceof iy4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof xv6) {
                            ((xv6) obj).g();
                        }
                    }
                    break;
                }
                break;
            default:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                photoViewer.o4 = null;
                mn8 mn8Var = photoViewer.f0;
                if (mn8Var != null) {
                    mn8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.d1(rn8Var);
                    photoViewer.f0.setScaleX(1.0f);
                    photoViewer.f0.setScaleY(1.0f);
                    MediaController.y().D0();
                    if (photoViewer.C7 && !photoViewer.D7 && (abstractList2 = photoViewer.g7) != null && !(abstractList2 instanceof iy4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof xv6) {
                                ((xv6) obj2).g();
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
