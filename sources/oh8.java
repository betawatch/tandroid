// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class oh8 extends j26 {
    public boolean X1;
    public final /* synthetic */ PhotoViewer Y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, wr6 wr6Var, ef8 ef8Var, wue wueVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, wr6Var, ef8Var, wueVar);
        this.Y1 = photoViewer;
    }

    @Override // j26
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.Y1.i0;
    }

    @Override // j26
    public final long getCaptionsTrimEnd() {
        sg8 sg8Var = this.Y1.g8;
        if (sg8Var == null) {
            return 0L;
        }
        return (long) (sg8Var.getRightProgress() * r3.y0());
    }

    @Override // j26
    public final long getCaptionsTrimStart() {
        sg8 sg8Var = this.Y1.g8;
        if (sg8Var == null) {
            return 0L;
        }
        return (long) (sg8Var.getLeftProgress() * r3.y0());
    }

    @Override // j26
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.Y1;
        if (!photoViewer.v1 || photoViewer.g5 == null || (i = photoViewer.g2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.g5);
    }

    @Override // j26
    public final long getCaptionsVideoPosition() {
        bof bofVar = this.Y1.J2;
        if (bofVar != null) {
            return bofVar.S();
        }
        return 0L;
    }

    @Override // j26
    public final int getPKeyboardHeight() {
        d16 d16Var = this.Y1.O1;
        if (d16Var != null) {
            return d16Var.l;
        }
        return 0;
    }

    @Override // j26
    public final void k0(boolean z) {
        PhotoViewer photoViewer = this.Y1;
        if (photoViewer.J2 != null) {
            photoViewer.K2 = false;
            photoViewer.n();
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
