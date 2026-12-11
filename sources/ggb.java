// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ggb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kgb b;
    public final /* synthetic */ vn7 c;

    public /* synthetic */ ggb(kgb kgbVar, vn7 vn7Var, byte b) {
        this.a = b;
        this.b = kgbVar;
        this.c = vn7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ggb ggbVar;
        byte b = this.a;
        vn7 vn7Var = this.c;
        kgb kgbVar = this.b;
        switch (b) {
            case 0:
                vn7Var.a(kgbVar.d1);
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
                        int s = MediaController.s(mediaExtractor, false);
                        mediaExtractor.selectTrack(s);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(s);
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
                        ggbVar = new ggb(kgbVar, vn7Var, b2);
                    } catch (Exception e) {
                        lf4.g(e, true);
                        kgbVar.d1 = kgbVar.d1;
                        ggbVar = new ggb(kgbVar, vn7Var, b2);
                    }
                    am.f3(ggbVar);
                    return;
                } catch (Throwable th) {
                    kgbVar.d1 = kgbVar.d1;
                    am.f3(new ggb(kgbVar, vn7Var, b2));
                    throw th;
                }
        }
    }
}
