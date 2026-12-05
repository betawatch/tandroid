// default package

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mi8 implements imc {
    public final /* synthetic */ PhotoViewer a;

    public mi8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // imc
    public final void b(long j, long j2, mr4 mr4Var, MediaFormat mediaFormat) {
        bnc bncVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (bncVar = photoViewer.G2) == null) {
            return;
        }
        pl.e3(new s38(this, bncVar, (byte) 24));
    }
}
