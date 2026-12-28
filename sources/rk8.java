// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rk8 extends t56 {
    public boolean X1;
    public final /* synthetic */ PhotoViewer Y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, nu6 nu6Var, hi8 hi8Var, wie wieVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, nu6Var, hi8Var, wieVar);
        this.Y1 = photoViewer;
    }

    @Override // t56
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.Y1.i0;
    }

    @Override // t56
    public final long getCaptionsTrimEnd() {
        vj8 vj8Var = this.Y1.c8;
        if (vj8Var == null) {
            return 0L;
        }
        return (long) (vj8Var.getRightProgress() * r3.A0());
    }

    @Override // t56
    public final long getCaptionsTrimStart() {
        vj8 vj8Var = this.Y1.c8;
        if (vj8Var == null) {
            return 0L;
        }
        return (long) (vj8Var.getLeftProgress() * r3.A0());
    }

    @Override // t56
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.Y1;
        if (!photoViewer.v1 || photoViewer.g5 == null || (i = photoViewer.g2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.g5);
    }

    @Override // t56
    public final long getCaptionsVideoPosition() {
        ccf ccfVar = this.Y1.J2;
        if (ccfVar != null) {
            return ccfVar.S();
        }
        return 0L;
    }

    @Override // t56
    public final int getPKeyboardHeight() {
        n46 n46Var = this.Y1.O1;
        if (n46Var != null) {
            return n46Var.l;
        }
        return 0;
    }

    @Override // t56
    public final void k0(boolean z) {
        PhotoViewer photoViewer = this.Y1;
        if (photoViewer.J2 != null) {
            photoViewer.K2 = false;
            photoViewer.n();
            if (z) {
                photoViewer.J2.f0();
            } else {
                if (photoViewer.U0()) {
                    return;
                }
                photoViewer.J2.g0();
            }
        }
    }
}
