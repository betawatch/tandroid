// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ug8 extends y16 {
    public boolean i2;
    public final /* synthetic */ PhotoViewer j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, jr6 jr6Var, je8 je8Var, atb atbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, jr6Var, je8Var, atbVar);
        this.j2 = photoViewer;
    }

    @Override // y16
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.j2.f0;
    }

    @Override // y16
    public final long getCaptionsTrimEnd() {
        yf8 yf8Var = this.j2.Y7;
        if (yf8Var == null) {
            return 0L;
        }
        return (long) (yf8Var.getRightProgress() * r3.z0());
    }

    @Override // y16
    public final long getCaptionsTrimStart() {
        yf8 yf8Var = this.j2.Y7;
        if (yf8Var == null) {
            return 0L;
        }
        return (long) (yf8Var.getLeftProgress() * r3.z0());
    }

    @Override // y16
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.j2;
        if (!photoViewer.s1 || photoViewer.d5 == null || (i = photoViewer.d2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.d5);
    }

    @Override // y16
    public final long getCaptionsVideoPosition() {
        rkc rkcVar = this.j2.G2;
        if (rkcVar != null) {
            return rkcVar.S();
        }
        return 0L;
    }

    @Override // y16
    public final int getPKeyboardHeight() {
        s06 s06Var = this.j2.L1;
        if (s06Var != null) {
            return s06Var.l;
        }
        return 0;
    }

    @Override // y16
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
