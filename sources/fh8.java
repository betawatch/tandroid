// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class fh8 implements ukc {
    public final /* synthetic */ PhotoViewer a;

    public fh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // ukc
    public final void b(long j, long j2, er4 er4Var, MediaFormat mediaFormat) {
        mlc mlcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (mlcVar = photoViewer.G2) == null) {
            return;
        }
        pl.e3(new d78(this, mlcVar, (byte) 14));
    }
}
