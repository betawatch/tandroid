// default package

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;
    public final /* synthetic */ gn8 c;

    public /* synthetic */ bk8(PhotoViewer photoViewer, gn8 gn8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = gn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rqa rqaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        gn8 gn8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.l0.setImageBitmap(null);
                if (gn8Var != null && !nm.S1() && (rqaVar = gn8Var.m) != null) {
                    rqaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.k0.getParent() != null) {
                        ((WindowManager) photoViewer.H.getSystemService("window")).removeView(photoViewer.k0);
                        photoViewer.b1();
                        break;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                photoViewer.r4 = null;
                photoViewer.i0.setLayerType(0, null);
                photoViewer.p4 = (byte) 0;
                photoViewer.I0();
                photoViewer.d1(gn8Var);
                MediaController.x().D0();
                if (photoViewer.J7 && !photoViewer.K7 && (abstractList = photoViewer.j7) != null && !(abstractList instanceof ez4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof bw6) {
                            ((bw6) obj).g();
                        }
                    }
                    break;
                }
                break;
            default:
                Drawable[] drawableArr3 = PhotoViewer.m9;
                photoViewer.r4 = null;
                bn8 bn8Var = photoViewer.i0;
                if (bn8Var != null) {
                    bn8Var.setLayerType(0, null);
                    photoViewer.p4 = (byte) 0;
                    photoViewer.d1(gn8Var);
                    photoViewer.i0.setScaleX(1.0f);
                    photoViewer.i0.setScaleY(1.0f);
                    MediaController.x().D0();
                    if (photoViewer.J7 && !photoViewer.K7 && (abstractList2 = photoViewer.j7) != null && !(abstractList2 instanceof ez4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof bw6) {
                                ((bw6) obj2).g();
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
