// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class as8 implements izc {
    public final /* synthetic */ PhotoViewer a;

    public as8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // izc
    public final void a(long j, long j2, gx4 gx4Var, MediaFormat mediaFormat) {
        a1d a1dVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.L4 || (a1dVar = photoViewer.J2) == null) {
            return;
        }
        cn.g3(new vk8(this, a1dVar, (byte) 10));
    }
}
