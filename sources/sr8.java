// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sr8 extends ra6 {
    public boolean W1;
    public final /* synthetic */ PhotoViewer X1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, h07 h07Var, hp8 hp8Var, f6c f6cVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, h07Var, hp8Var, f6cVar);
        this.X1 = photoViewer;
    }

    @Override // ra6
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.X1.i0;
    }

    @Override // ra6
    public final long getCaptionsTrimEnd() {
        vq8 vq8Var = this.X1.c8;
        if (vq8Var == null) {
            return 0L;
        }
        return (long) (vq8Var.getRightProgress() * r3.y0());
    }

    @Override // ra6
    public final long getCaptionsTrimStart() {
        vq8 vq8Var = this.X1.c8;
        if (vq8Var == null) {
            return 0L;
        }
        return (long) (vq8Var.getLeftProgress() * r3.y0());
    }

    @Override // ra6
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.X1;
        if (!photoViewer.v1 || photoViewer.g5 == null || (i = photoViewer.g2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.g5);
    }

    @Override // ra6
    public final long getCaptionsVideoPosition() {
        b0d b0dVar = this.X1.J2;
        if (b0dVar != null) {
            return b0dVar.S();
        }
        return 0L;
    }

    @Override // ra6
    public final int getPKeyboardHeight() {
        k96 k96Var = this.X1.O1;
        if (k96Var != null) {
            return k96Var.l;
        }
        return 0;
    }

    @Override // ra6
    public final void k0(boolean z) {
        PhotoViewer photoViewer = this.X1;
        if (photoViewer.J2 != null) {
            photoViewer.K2 = false;
            photoViewer.m();
            if (z) {
                photoViewer.J2.f0();
            } else {
                if (photoViewer.T0()) {
                    return;
                }
                photoViewer.J2.g0();
            }
        }
    }
}
