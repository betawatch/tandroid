// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bs8 extends pb6 {
    public boolean X1;
    public final /* synthetic */ PhotoViewer Y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, x07 x07Var, qp8 qp8Var, bqd bqdVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, x07Var, qp8Var, bqdVar);
        this.Y1 = photoViewer;
    }

    @Override // pb6
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.Y1.i0;
    }

    @Override // pb6
    public final long getCaptionsTrimEnd() {
        er8 er8Var = this.Y1.c8;
        if (er8Var == null) {
            return 0L;
        }
        return (long) (er8Var.getRightProgress() * r3.A0());
    }

    @Override // pb6
    public final long getCaptionsTrimStart() {
        er8 er8Var = this.Y1.c8;
        if (er8Var == null) {
            return 0L;
        }
        return (long) (er8Var.getLeftProgress() * r3.A0());
    }

    @Override // pb6
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.Y1;
        if (!photoViewer.v1 || photoViewer.g5 == null || (i = photoViewer.g2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.g5);
    }

    @Override // pb6
    public final long getCaptionsVideoPosition() {
        cke ckeVar = this.Y1.J2;
        if (ckeVar != null) {
            return ckeVar.S();
        }
        return 0L;
    }

    @Override // pb6
    public final int getPKeyboardHeight() {
        ia6 ia6Var = this.Y1.O1;
        if (ia6Var != null) {
            return ia6Var.l;
        }
        return 0;
    }

    @Override // pb6
    public final void l0(boolean z) {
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
