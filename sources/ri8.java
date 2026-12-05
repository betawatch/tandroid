// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ri8 extends d36 {
    public boolean m2;
    public final /* synthetic */ PhotoViewer n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, os6 os6Var, hg8 hg8Var, hvb hvbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, os6Var, hg8Var, hvbVar);
        this.n2 = photoViewer;
    }

    @Override // d36
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.n2.f0;
    }

    @Override // d36
    public final long getCaptionsTrimEnd() {
        vh8 vh8Var = this.n2.Y7;
        if (vh8Var == null) {
            return 0L;
        }
        return (long) (vh8Var.getRightProgress() * r3.z0());
    }

    @Override // d36
    public final long getCaptionsTrimStart() {
        vh8 vh8Var = this.n2.Y7;
        if (vh8Var == null) {
            return 0L;
        }
        return (long) (vh8Var.getLeftProgress() * r3.z0());
    }

    @Override // d36
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.n2;
        if (!photoViewer.s1 || photoViewer.d5 == null || (i = photoViewer.d2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.d5);
    }

    @Override // d36
    public final long getCaptionsVideoPosition() {
        bnc bncVar = this.n2.G2;
        if (bncVar != null) {
            return bncVar.S();
        }
        return 0L;
    }

    @Override // d36
    public final int getPKeyboardHeight() {
        x16 x16Var = this.n2.L1;
        if (x16Var != null) {
            return x16Var.l;
        }
        return 0;
    }

    @Override // d36
    public final void s0(boolean z) {
        PhotoViewer photoViewer = this.n2;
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
