// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class qrb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ urb b;
    public final /* synthetic */ gi7 c;

    public /* synthetic */ qrb(urb urbVar, gi7 gi7Var, byte b) {
        this.a = b;
        this.b = urbVar;
        this.c = gi7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qrb qrbVar;
        byte b = this.a;
        gi7 gi7Var = this.c;
        urb urbVar = this.b;
        switch (b) {
            case 0:
                gi7Var.a(urbVar.d1);
                return;
            default:
                urbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        trb trbVar = urbVar.d1;
                        if (trbVar == null) {
                            trbVar = new trb();
                            urbVar.d1 = trbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(urbVar.L.getAbsolutePath());
                        int r = MediaController.r(mediaExtractor, false);
                        mediaExtractor.selectTrack(r);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
                        if (trackFormat.containsKey("color-transfer")) {
                            trbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            trbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        urbVar.d1 = urbVar.d1;
                        qrbVar = new qrb(urbVar, gi7Var, b2);
                    } catch (Exception e) {
                        mk4.g(e, true);
                        urbVar.d1 = urbVar.d1;
                        qrbVar = new qrb(urbVar, gi7Var, b2);
                    }
                    an.h3(qrbVar);
                    return;
                } catch (Throwable th) {
                    urbVar.d1 = urbVar.d1;
                    an.h3(new qrb(urbVar, gi7Var, b2));
                    throw th;
                }
        }
    }
}
