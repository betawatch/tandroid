// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jh8 extends s26 {
    public boolean m2;
    public final /* synthetic */ PhotoViewer n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, cs6 cs6Var, ye8 ye8Var, rtb rtbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, cs6Var, ye8Var, rtbVar);
        this.n2 = photoViewer;
    }

    @Override // s26
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.n2.f0;
    }

    @Override // s26
    public final long getCaptionsTrimEnd() {
        ng8 ng8Var = this.n2.Y7;
        if (ng8Var == null) {
            return 0L;
        }
        return (long) (ng8Var.getRightProgress() * r3.z0());
    }

    @Override // s26
    public final long getCaptionsTrimStart() {
        ng8 ng8Var = this.n2.Y7;
        if (ng8Var == null) {
            return 0L;
        }
        return (long) (ng8Var.getLeftProgress() * r3.z0());
    }

    @Override // s26
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.n2;
        if (!photoViewer.s1 || photoViewer.d5 == null || (i = photoViewer.d2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.d5);
    }

    @Override // s26
    public final long getCaptionsVideoPosition() {
        llc llcVar = this.n2.G2;
        if (llcVar != null) {
            return llcVar.S();
        }
        return 0L;
    }

    @Override // s26
    public final int getPKeyboardHeight() {
        m16 m16Var = this.n2.L1;
        if (m16Var != null) {
            return m16Var.l;
        }
        return 0;
    }

    @Override // s26
    public final void s0(boolean z) {
        PhotoViewer photoViewer = this.n2;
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
