// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bl8 extends m56 {
    public boolean T1;
    public final /* synthetic */ PhotoViewer U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, nu6 nu6Var, ri8 ri8Var, cyb cybVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, nu6Var, ri8Var, cybVar);
        this.U1 = photoViewer;
    }

    @Override // m56
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.U1.f0;
    }

    @Override // m56
    public final long getCaptionsTrimEnd() {
        fk8 fk8Var = this.U1.Z7;
        if (fk8Var == null) {
            return 0L;
        }
        return (long) (fk8Var.getRightProgress() * r3.z0());
    }

    @Override // m56
    public final long getCaptionsTrimStart() {
        fk8 fk8Var = this.U1.Z7;
        if (fk8Var == null) {
            return 0L;
        }
        return (long) (fk8Var.getLeftProgress() * r3.z0());
    }

    @Override // m56
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.U1;
        if (!photoViewer.s1 || photoViewer.d5 == null || (i = photoViewer.d2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.d5);
    }

    @Override // m56
    public final long getCaptionsVideoPosition() {
        xpc xpcVar = this.U1.G2;
        if (xpcVar != null) {
            return xpcVar.S();
        }
        return 0L;
    }

    @Override // m56
    public final int getPKeyboardHeight() {
        g46 g46Var = this.U1.L1;
        if (g46Var != null) {
            return g46Var.l;
        }
        return 0;
    }

    @Override // m56
    public final void k0(boolean z) {
        PhotoViewer photoViewer = this.U1;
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
