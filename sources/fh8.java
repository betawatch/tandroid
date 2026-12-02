// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
