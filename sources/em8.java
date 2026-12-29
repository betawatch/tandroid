// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class em8 implements gef {
    public final /* synthetic */ PhotoViewer a;

    public em8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // gef
    public final void a(long j, long j2, et4 et4Var, MediaFormat mediaFormat) {
        yff yffVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.L4 || (yffVar = photoViewer.J2) == null) {
            return;
        }
        nm.h3(new oc8(this, yffVar, (byte) 15));
    }
}
