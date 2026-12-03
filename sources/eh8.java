// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class eh8 implements tkc {
    public final /* synthetic */ PhotoViewer a;

    public eh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // tkc
    public final void b(long j, long j2, cr4 cr4Var, MediaFormat mediaFormat) {
        llc llcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (llcVar = photoViewer.G2) == null) {
            return;
        }
        ol.d3(new c78(this, llcVar, (byte) 14));
    }
}
