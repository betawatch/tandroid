// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kf8 implements ric {
    public final /* synthetic */ PhotoViewer a;

    public kf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // ric
    public final void b(long j, long j2, np4 np4Var, MediaFormat mediaFormat) {
        jjc jjcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (jjcVar = photoViewer.G2) == null) {
            return;
        }
        hl.d3(new i58(this, jjcVar, (byte) 14));
    }
}
