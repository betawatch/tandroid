// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class at8 implements u0d {
    public final /* synthetic */ PhotoViewer a;

    public at8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // u0d
    public final void a(long j, long j2, ix4 ix4Var, MediaFormat mediaFormat) {
        m2d m2dVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.L4 || (m2dVar = photoViewer.J2) == null) {
            return;
        }
        cn.g3(new bj8(this, m2dVar, (byte) 13));
    }
}
