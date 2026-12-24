// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ft8 extends zb6 {
    public boolean X1;
    public final /* synthetic */ PhotoViewer Y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, s17 s17Var, vq8 vq8Var, h8c h8cVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, s17Var, vq8Var, h8cVar);
        this.Y1 = photoViewer;
    }

    @Override // zb6
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.Y1.i0;
    }

    @Override // zb6
    public final long getCaptionsTrimEnd() {
        js8 js8Var = this.Y1.c8;
        if (js8Var == null) {
            return 0L;
        }
        return (long) (js8Var.getRightProgress() * r3.A0());
    }

    @Override // zb6
    public final long getCaptionsTrimStart() {
        js8 js8Var = this.Y1.c8;
        if (js8Var == null) {
            return 0L;
        }
        return (long) (js8Var.getLeftProgress() * r3.A0());
    }

    @Override // zb6
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.Y1;
        if (!photoViewer.v1 || photoViewer.g5 == null || (i = photoViewer.g2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.g5);
    }

    @Override // zb6
    public final long getCaptionsVideoPosition() {
        m2d m2dVar = this.Y1.J2;
        if (m2dVar != null) {
            return m2dVar.S();
        }
        return 0L;
    }

    @Override // zb6
    public final int getPKeyboardHeight() {
        sa6 sa6Var = this.Y1.O1;
        if (sa6Var != null) {
            return sa6Var.l;
        }
        return 0;
    }

    @Override // zb6
    public final void k0(boolean z) {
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
