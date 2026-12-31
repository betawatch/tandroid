// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jh8 implements jmf {
    public final /* synthetic */ PhotoViewer a;

    public jh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // jmf
    public final void a(long j, long j2, qq4 qq4Var, MediaFormat mediaFormat) {
        bof bofVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.L4 || (bofVar = photoViewer.J2) == null) {
            return;
        }
        pm.h3(new y78(this, bofVar, (byte) 15));
    }
}
