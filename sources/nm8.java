// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nm8 implements ksc {
    public final /* synthetic */ PhotoViewer a;

    public nm8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // ksc
    public final void b(long j, long j2, is4 is4Var, MediaFormat mediaFormat) {
        ctc ctcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (ctcVar = photoViewer.G2) == null) {
            return;
        }
        bm.g3(new vk8(this, ctcVar, (byte) 3));
    }
}
