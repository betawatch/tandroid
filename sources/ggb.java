// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ggb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kgb b;
    public final /* synthetic */ gb7 c;

    public /* synthetic */ ggb(kgb kgbVar, gb7 gb7Var, byte b) {
        this.a = b;
        this.b = kgbVar;
        this.c = gb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ggb ggbVar;
        byte b = this.a;
        gb7 gb7Var = this.c;
        kgb kgbVar = this.b;
        switch (b) {
            case 0:
                gb7Var.a(kgbVar.d1);
                return;
            default:
                kgbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        jgb jgbVar = kgbVar.d1;
                        if (jgbVar == null) {
                            jgbVar = new jgb();
                            kgbVar.d1 = jgbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(kgbVar.L.getAbsolutePath());
                        int r = MediaController.r(mediaExtractor, false);
                        mediaExtractor.selectTrack(r);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
                        if (trackFormat.containsKey("color-transfer")) {
                            jgbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            jgbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        kgbVar.d1 = kgbVar.d1;
                        ggbVar = new ggb(kgbVar, gb7Var, b2);
                    } catch (Exception e) {
                        tg4.g(e, true);
                        kgbVar.d1 = kgbVar.d1;
                        ggbVar = new ggb(kgbVar, gb7Var, b2);
                    }
                    nm.h3(ggbVar);
                    return;
                } catch (Throwable th) {
                    kgbVar.d1 = kgbVar.d1;
                    nm.h3(new ggb(kgbVar, gb7Var, b2));
                    throw th;
                }
        }
    }
}
