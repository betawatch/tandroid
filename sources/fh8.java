// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fh8 implements ukc {
    public final /* synthetic */ PhotoViewer a;

    public fh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // ukc
    public final void b(long j, long j2, dr4 dr4Var, MediaFormat mediaFormat) {
        mlc mlcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (mlcVar = photoViewer.G2) == null) {
            return;
        }
        ol.d3(new d78(this, mlcVar, (byte) 14));
    }
}
