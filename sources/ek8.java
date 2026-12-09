// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ek8 extends o46 {
    public boolean S1;
    public final /* synthetic */ PhotoViewer T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, zt6 zt6Var, th8 th8Var, iwb iwbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, zt6Var, th8Var, iwbVar);
        this.T1 = photoViewer;
    }

    @Override // o46
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.T1.f0;
    }

    @Override // o46
    public final long getCaptionsTrimEnd() {
        hj8 hj8Var = this.T1.Z7;
        if (hj8Var == null) {
            return 0L;
        }
        return (long) (hj8Var.getRightProgress() * r3.z0());
    }

    @Override // o46
    public final long getCaptionsTrimStart() {
        hj8 hj8Var = this.T1.Z7;
        if (hj8Var == null) {
            return 0L;
        }
        return (long) (hj8Var.getLeftProgress() * r3.z0());
    }

    @Override // o46
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.T1;
        if (!photoViewer.s1 || photoViewer.d5 == null || (i = photoViewer.d2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.d5);
    }

    @Override // o46
    public final long getCaptionsVideoPosition() {
        doc docVar = this.T1.G2;
        if (docVar != null) {
            return docVar.S();
        }
        return 0L;
    }

    @Override // o46
    public final int getPKeyboardHeight() {
        h36 h36Var = this.T1.L1;
        if (h36Var != null) {
            return h36Var.l;
        }
        return 0;
    }

    @Override // o46
    public final void k0(boolean z) {
        PhotoViewer photoViewer = this.T1;
        if (photoViewer.G2 != null) {
            photoViewer.H2 = false;
            photoViewer.n();
            if (z) {
                photoViewer.G2.f0();
            } else {
                if (photoViewer.T0()) {
                    return;
                }
                photoViewer.G2.g0();
            }
        }
    }
}
