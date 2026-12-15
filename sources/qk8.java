// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qk8 implements uoc {
    public final /* synthetic */ PhotoViewer a;

    public qk8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // uoc
    public final void b(long j, long j2, fs4 fs4Var, MediaFormat mediaFormat) {
        mpc mpcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (mpcVar = photoViewer.G2) == null) {
            return;
        }
        bm.f3(new p48(this, mpcVar, (byte) 27));
    }
}
