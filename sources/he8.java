// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class he8 extends yz5 {
    public boolean c2;
    public final /* synthetic */ PhotoViewer d2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, jp6 jp6Var, yb8 yb8Var, kqb kqbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, jp6Var, yb8Var, kqbVar);
        this.d2 = photoViewer;
    }

    @Override // yz5
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.d2.f0;
    }

    @Override // yz5
    public final long getCaptionsTrimEnd() {
        ld8 ld8Var = this.d2.X7;
        if (ld8Var == null) {
            return 0L;
        }
        return (long) (ld8Var.getRightProgress() * r3.z0());
    }

    @Override // yz5
    public final long getCaptionsTrimStart() {
        ld8 ld8Var = this.d2.X7;
        if (ld8Var == null) {
            return 0L;
        }
        return (long) (ld8Var.getLeftProgress() * r3.z0());
    }

    @Override // yz5
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.d2;
        if (!photoViewer.s1 || photoViewer.d5 == null || (i = photoViewer.d2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.d5);
    }

    @Override // yz5
    public final long getCaptionsVideoPosition() {
        bic bicVar = this.d2.G2;
        if (bicVar != null) {
            return bicVar.S();
        }
        return 0L;
    }

    @Override // yz5
    public final int getPKeyboardHeight() {
        sy5 sy5Var = this.d2.L1;
        if (sy5Var != null) {
            return sy5Var.l;
        }
        return 0;
    }

    @Override // yz5
    public final void q0(boolean z) {
        PhotoViewer photoViewer = this.d2;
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
