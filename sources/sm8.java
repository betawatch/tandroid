// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class sm8 extends y56 {
    public boolean U1;
    public final /* synthetic */ PhotoViewer V1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, ov6 ov6Var, gk8 gk8Var, k0c k0cVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, ov6Var, gk8Var, k0cVar);
        this.V1 = photoViewer;
    }

    @Override // y56
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.V1.f0;
    }

    @Override // y56
    public final long getCaptionsTrimEnd() {
        vl8 vl8Var = this.V1.Z7;
        if (vl8Var == null) {
            return 0L;
        }
        return (long) (vl8Var.getRightProgress() * r3.A0());
    }

    @Override // y56
    public final long getCaptionsTrimStart() {
        vl8 vl8Var = this.V1.Z7;
        if (vl8Var == null) {
            return 0L;
        }
        return (long) (vl8Var.getLeftProgress() * r3.A0());
    }

    @Override // y56
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.V1;
        if (!photoViewer.s1 || photoViewer.d5 == null || (i = photoViewer.d2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.d5);
    }

    @Override // y56
    public final long getCaptionsVideoPosition() {
        ctc ctcVar = this.V1.G2;
        if (ctcVar != null) {
            return ctcVar.S();
        }
        return 0L;
    }

    @Override // y56
    public final int getPKeyboardHeight() {
        r46 r46Var = this.V1.L1;
        if (r46Var != null) {
            return r46Var.l;
        }
        return 0;
    }

    @Override // y56
    public final void l0(boolean z) {
        PhotoViewer photoViewer = this.V1;
        if (photoViewer.G2 != null) {
            photoViewer.H2 = false;
            photoViewer.n();
            if (z) {
                photoViewer.G2.f0();
            } else {
                if (photoViewer.U0()) {
                    return;
                }
                photoViewer.G2.g0();
            }
        }
    }
}
