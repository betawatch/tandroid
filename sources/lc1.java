// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc1 b;

    public /* synthetic */ lc1(oc1 oc1Var, byte b) {
        this.a = b;
        this.b = oc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oc1 oc1Var = this.b;
        switch (b) {
            case 0:
                if (oc1Var.r1) {
                    oc1Var.r1 = false;
                    oc1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.m9;
                oc1Var.setVisibility(8);
                break;
        }
    }
}
