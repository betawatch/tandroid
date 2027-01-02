// default package

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;
    public final /* synthetic */ rf8 c;

    public /* synthetic */ nc8(PhotoViewer photoViewer, rf8 rf8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = rf8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nfa nfaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        rf8 rf8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.l0.setImageBitmap(null);
                if (rf8Var != null && !pm.S1() && (nfaVar = rf8Var.m) != null) {
                    nfaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.k0.getParent() != null) {
                        ((WindowManager) photoViewer.H.getSystemService("window")).removeView(photoViewer.k0);
                        photoViewer.b1();
                        break;
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                photoViewer.r4 = null;
                photoViewer.i0.setLayerType(0, null);
                photoViewer.p4 = (byte) 0;
                photoViewer.I0();
                photoViewer.d1(rf8Var);
                MediaController.x().D0();
                if (photoViewer.J7 && !photoViewer.K7 && (abstractList = photoViewer.j7) != null && !(abstractList instanceof uu4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof vp6) {
                            ((vp6) obj).g();
                        }
                    }
                    break;
                }
                break;
            default:
                Drawable[] drawableArr3 = PhotoViewer.m9;
                photoViewer.r4 = null;
                mf8 mf8Var = photoViewer.i0;
                if (mf8Var != null) {
                    mf8Var.setLayerType(0, null);
                    photoViewer.p4 = (byte) 0;
                    photoViewer.d1(rf8Var);
                    photoViewer.i0.setScaleX(1.0f);
                    photoViewer.i0.setScaleY(1.0f);
                    MediaController.x().D0();
                    if (photoViewer.J7 && !photoViewer.K7 && (abstractList2 = photoViewer.j7) != null && !(abstractList2 instanceof uu4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof vp6) {
                                ((vp6) obj2).g();
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
