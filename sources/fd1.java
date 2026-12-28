// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id1 b;

    public /* synthetic */ fd1(id1 id1Var, byte b) {
        this.a = b;
        this.b = id1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        id1 id1Var = this.b;
        switch (b) {
            case 0:
                if (id1Var.r1) {
                    id1Var.r1 = false;
                    id1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.i9;
                id1Var.setVisibility(8);
                break;
        }
    }
}
