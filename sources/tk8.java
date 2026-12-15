// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class tk8 implements bpc {
    public final /* synthetic */ PhotoViewer a;

    public tk8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // bpc
    public final void b(long j, long j2, hs4 hs4Var, MediaFormat mediaFormat) {
        tpc tpcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (tpcVar = photoViewer.G2) == null) {
            return;
        }
        bm.f3(new g28(this, tpcVar, (byte) 28));
    }
}
