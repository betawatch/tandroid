// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pf8 extends b16 {
    public boolean i2;
    public final /* synthetic */ PhotoViewer j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, mq6 mq6Var, fd8 fd8Var, trb trbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, mq6Var, fd8Var, trbVar);
        this.j2 = photoViewer;
    }

    @Override // b16
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.j2.f0;
    }

    @Override // b16
    public final long getCaptionsTrimEnd() {
        te8 te8Var = this.j2.Y7;
        if (te8Var == null) {
            return 0L;
        }
        return (long) (te8Var.getRightProgress() * r3.z0());
    }

    @Override // b16
    public final long getCaptionsTrimStart() {
        te8 te8Var = this.j2.Y7;
        if (te8Var == null) {
            return 0L;
        }
        return (long) (te8Var.getLeftProgress() * r3.z0());
    }

    @Override // b16
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.j2;
        if (!photoViewer.s1 || photoViewer.d5 == null || (i = photoViewer.d2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.d5);
    }

    @Override // b16
    public final long getCaptionsVideoPosition() {
        jjc jjcVar = this.j2.G2;
        if (jjcVar != null) {
            return jjcVar.S();
        }
        return 0L;
    }

    @Override // b16
    public final int getPKeyboardHeight() {
        vz5 vz5Var = this.j2.L1;
        if (vz5Var != null) {
            return vz5Var.l;
        }
        return 0;
    }

    @Override // b16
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
