// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mr8 implements jyc {
    public final /* synthetic */ PhotoViewer a;

    public mr8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // jyc
    public final void a(long j, long j2, ew4 ew4Var, MediaFormat mediaFormat) {
        b0d b0dVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.L4 || (b0dVar = photoViewer.J2) == null) {
            return;
        }
        cm.f3(new ik8(this, b0dVar, (byte) 10));
    }
}
