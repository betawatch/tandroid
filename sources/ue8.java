// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ue8 extends g06 {
    public boolean X1;
    public final /* synthetic */ PhotoViewer Y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, op6 op6Var, lc8 lc8Var, ave aveVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, op6Var, lc8Var, aveVar);
        this.Y1 = photoViewer;
    }

    @Override // g06
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.Y1.i0;
    }

    @Override // g06
    public final long getCaptionsTrimEnd() {
        zd8 zd8Var = this.Y1.g8;
        if (zd8Var == null) {
            return 0L;
        }
        return (long) (zd8Var.getRightProgress() * r3.A0());
    }

    @Override // g06
    public final long getCaptionsTrimStart() {
        zd8 zd8Var = this.Y1.g8;
        if (zd8Var == null) {
            return 0L;
        }
        return (long) (zd8Var.getLeftProgress() * r3.A0());
    }

    @Override // g06
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.Y1;
        if (!photoViewer.v1 || photoViewer.g5 == null || (i = photoViewer.g2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.g5);
    }

    @Override // g06
    public final long getCaptionsVideoPosition() {
        aof aofVar = this.Y1.J2;
        if (aofVar != null) {
            return aofVar.S();
        }
        return 0L;
    }

    @Override // g06
    public final int getPKeyboardHeight() {
        bz5 bz5Var = this.Y1.O1;
        if (bz5Var != null) {
            return bz5Var.l;
        }
        return 0;
    }

    @Override // g06
    public final void k0(boolean z) {
        PhotoViewer photoViewer = this.Y1;
        if (photoViewer.J2 != null) {
            photoViewer.K2 = false;
            photoViewer.n();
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
