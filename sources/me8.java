// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class me8 implements uhc {
    public final /* synthetic */ PhotoViewer a;

    public me8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // uhc
    public final void b(long j, long j2, np4 np4Var, MediaFormat mediaFormat) {
        mic micVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (micVar = photoViewer.G2) == null) {
            return;
        }
        hm.c3(new h78(this, micVar, (byte) 10));
    }
}
