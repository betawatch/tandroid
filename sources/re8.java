// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class re8 extends t06 {
    public boolean i2;
    public final /* synthetic */ PhotoViewer j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, dq6 dq6Var, hc8 hc8Var, wqb wqbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, dq6Var, hc8Var, wqbVar);
        this.j2 = photoViewer;
    }

    @Override // t06
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.j2.f0;
    }

    @Override // t06
    public final long getCaptionsTrimEnd() {
        vd8 vd8Var = this.j2.Y7;
        if (vd8Var == null) {
            return 0L;
        }
        return (long) (vd8Var.getRightProgress() * r3.z0());
    }

    @Override // t06
    public final long getCaptionsTrimStart() {
        vd8 vd8Var = this.j2.Y7;
        if (vd8Var == null) {
            return 0L;
        }
        return (long) (vd8Var.getLeftProgress() * r3.z0());
    }

    @Override // t06
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.j2;
        if (!photoViewer.s1 || photoViewer.d5 == null || (i = photoViewer.d2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.d5);
    }

    @Override // t06
    public final long getCaptionsVideoPosition() {
        mic micVar = this.j2.G2;
        if (micVar != null) {
            return micVar.S();
        }
        return 0L;
    }

    @Override // t06
    public final int getPKeyboardHeight() {
        nz5 nz5Var = this.j2.L1;
        if (nz5Var != null) {
            return nz5Var.l;
        }
        return 0;
    }

    @Override // t06
    public final void q0(boolean z) {
        PhotoViewer photoViewer = this.j2;
        if (photoViewer.G2 != null) {
            photoViewer.H2 = false;
            photoViewer.m();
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
