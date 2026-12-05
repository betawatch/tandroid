// default package

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;
    public final /* synthetic */ pj8 c;

    public /* synthetic */ kg8(PhotoViewer photoViewer, pj8 pj8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = pj8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qna qnaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        pj8 pj8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.i0.setImageBitmap(null);
                if (pj8Var != null && !pl.Q1() && (qnaVar = pj8Var.m) != null) {
                    qnaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.h0.getParent() != null) {
                        ((WindowManager) photoViewer.E.getSystemService("window")).removeView(photoViewer.h0);
                        photoViewer.a1();
                        break;
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                photoViewer.o4 = null;
                photoViewer.f0.setLayerType(0, null);
                photoViewer.m4 = (byte) 0;
                photoViewer.H0();
                photoViewer.c1(pj8Var);
                MediaController.z().J0();
                if (photoViewer.B7 && !photoViewer.C7 && (abstractList = photoViewer.g7) != null && !(abstractList instanceof dx4)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof ws6) {
                            ((ws6) obj).g();
                        }
                    }
                    break;
                }
                break;
            default:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer.o4 = null;
                kj8 kj8Var = photoViewer.f0;
                if (kj8Var != null) {
                    kj8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.c1(pj8Var);
                    photoViewer.f0.setScaleX(1.0f);
                    photoViewer.f0.setScaleY(1.0f);
                    MediaController.z().J0();
                    if (photoViewer.B7 && !photoViewer.C7 && (abstractList2 = photoViewer.g7) != null && !(abstractList2 instanceof dx4)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof ws6) {
                                ((ws6) obj2).g();
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
