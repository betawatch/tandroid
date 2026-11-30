// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ce8 implements jhc {
    public final /* synthetic */ PhotoViewer a;

    public ce8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // jhc
    public final void b(long j, long j2, ip4 ip4Var, MediaFormat mediaFormat) {
        bic bicVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (bicVar = photoViewer.G2) == null) {
            return;
        }
        gl.d3(new b48(this, bicVar, (byte) 13));
    }
}
