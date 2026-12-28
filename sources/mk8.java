// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mk8 implements kaf {
    public final /* synthetic */ PhotoViewer a;

    public mk8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // kaf
    public final void a(long j, long j2, dt4 dt4Var, MediaFormat mediaFormat) {
        ccf ccfVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.L4 || (ccfVar = photoViewer.J2) == null) {
            return;
        }
        nm.h3(new nd8(this, ccfVar, (byte) 10));
    }
}
