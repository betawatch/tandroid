// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ui8 implements pmc {
    public final /* synthetic */ PhotoViewer a;

    public ui8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // pmc
    public final void b(long j, long j2, or4 or4Var, MediaFormat mediaFormat) {
        inc incVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (incVar = photoViewer.G2) == null) {
            return;
        }
        ul.e3(new b58(this, incVar, (byte) 24));
    }
}
