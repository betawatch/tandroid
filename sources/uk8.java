// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class uk8 implements dpc {
    public final /* synthetic */ PhotoViewer a;

    public uk8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // dpc
    public final void b(long j, long j2, is4 is4Var, MediaFormat mediaFormat) {
        vpc vpcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (vpcVar = photoViewer.G2) == null) {
            return;
        }
        bm.f3(new h28(this, vpcVar, (byte) 28));
    }
}
