// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fs8 extends wb6 {
    public boolean X1;
    public final /* synthetic */ PhotoViewer Y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, d17 d17Var, vp8 vp8Var, z6c z6cVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, d17Var, vp8Var, z6cVar);
        this.Y1 = photoViewer;
    }

    @Override // wb6
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.Y1.i0;
    }

    @Override // wb6
    public final long getCaptionsTrimEnd() {
        jr8 jr8Var = this.Y1.c8;
        if (jr8Var == null) {
            return 0L;
        }
        return (long) (jr8Var.getRightProgress() * r3.A0());
    }

    @Override // wb6
    public final long getCaptionsTrimStart() {
        jr8 jr8Var = this.Y1.c8;
        if (jr8Var == null) {
            return 0L;
        }
        return (long) (jr8Var.getLeftProgress() * r3.A0());
    }

    @Override // wb6
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.Y1;
        if (!photoViewer.v1 || photoViewer.g5 == null || (i = photoViewer.g2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.g5);
    }

    @Override // wb6
    public final long getCaptionsVideoPosition() {
        a1d a1dVar = this.Y1.J2;
        if (a1dVar != null) {
            return a1dVar.S();
        }
        return 0L;
    }

    @Override // wb6
    public final int getPKeyboardHeight() {
        pa6 pa6Var = this.Y1.O1;
        if (pa6Var != null) {
            return pa6Var.l;
        }
        return 0;
    }

    @Override // wb6
    public final void l0(boolean z) {
        PhotoViewer photoViewer = this.Y1;
        if (photoViewer.J2 != null) {
            photoViewer.K2 = false;
            photoViewer.o();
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
