// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class pg8 implements zjc {
    public final /* synthetic */ PhotoViewer a;

    public pg8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // zjc
    public final void b(long j, long j2, jq4 jq4Var, MediaFormat mediaFormat) {
        rkc rkcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (rkcVar = photoViewer.G2) == null) {
            return;
        }
        gl.d3(new n68(this, rkcVar, (byte) 14));
    }
}
