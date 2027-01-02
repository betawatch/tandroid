// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pe8 implements jmf {
    public final /* synthetic */ PhotoViewer a;

    public pe8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // jmf
    public final void b(long j, long j2, wo4 wo4Var, MediaFormat mediaFormat) {
        aof aofVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.L4 || (aofVar = photoViewer.J2) == null) {
            return;
        }
        pm.h3(new j58(this, aofVar, (byte) 15));
    }
}
