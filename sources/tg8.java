// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tg8 extends z16 {
    public boolean i2;
    public final /* synthetic */ PhotoViewer j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, kr6 kr6Var, ie8 ie8Var, ysb ysbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, kr6Var, ie8Var, ysbVar);
        this.j2 = photoViewer;
    }

    @Override // z16
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.j2.f0;
    }

    @Override // z16
    public final long getCaptionsTrimEnd() {
        xf8 xf8Var = this.j2.Y7;
        if (xf8Var == null) {
            return 0L;
        }
        return (long) (xf8Var.getRightProgress() * r3.z0());
    }

    @Override // z16
    public final long getCaptionsTrimStart() {
        xf8 xf8Var = this.j2.Y7;
        if (xf8Var == null) {
            return 0L;
        }
        return (long) (xf8Var.getLeftProgress() * r3.z0());
    }

    @Override // z16
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.j2;
        if (!photoViewer.s1 || photoViewer.d5 == null || (i = photoViewer.d2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.d5);
    }

    @Override // z16
    public final long getCaptionsVideoPosition() {
        okc okcVar = this.j2.G2;
        if (okcVar != null) {
            return okcVar.S();
        }
        return 0L;
    }

    @Override // z16
    public final int getPKeyboardHeight() {
        t06 t06Var = this.j2.L1;
        if (t06Var != null) {
            return t06Var.l;
        }
        return 0;
    }

    @Override // z16
    public final void r0(boolean z) {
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
