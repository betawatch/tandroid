// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
