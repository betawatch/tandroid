// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc1 b;

    public /* synthetic */ qc1(tc1 tc1Var, byte b) {
        this.a = b;
        this.b = tc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tc1 tc1Var = this.b;
        switch (b) {
            case 0:
                if (tc1Var.o1) {
                    tc1Var.o1 = false;
                    tc1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.e9;
                tc1Var.setVisibility(8);
                break;
        }
    }
}
