// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class og8 implements wjc {
    public final /* synthetic */ PhotoViewer a;

    public og8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // wjc
    public final void b(long j, long j2, kq4 kq4Var, MediaFormat mediaFormat) {
        okc okcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (okcVar = photoViewer.G2) == null) {
            return;
        }
        gl.d3(new l68(this, okcVar, (byte) 13));
    }
}
