// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class bib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fib b;
    public final /* synthetic */ mc7 c;

    public /* synthetic */ bib(fib fibVar, mc7 mc7Var, byte b) {
        this.a = b;
        this.b = fibVar;
        this.c = mc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bib bibVar;
        byte b = this.a;
        mc7 mc7Var = this.c;
        fib fibVar = this.b;
        switch (b) {
            case 0:
                mc7Var.a(fibVar.d1);
                return;
            default:
                fibVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        eib eibVar = fibVar.d1;
                        if (eibVar == null) {
                            eibVar = new eib();
                            fibVar.d1 = eibVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(fibVar.L.getAbsolutePath());
                        int r = MediaController.r(mediaExtractor, false);
                        mediaExtractor.selectTrack(r);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
                        if (trackFormat.containsKey("color-transfer")) {
                            eibVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            eibVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        fibVar.d1 = fibVar.d1;
                        bibVar = new bib(fibVar, mc7Var, b2);
                    } catch (Exception e) {
                        ug4.g(e, true);
                        fibVar.d1 = fibVar.d1;
                        bibVar = new bib(fibVar, mc7Var, b2);
                    }
                    nm.h3(bibVar);
                    return;
                } catch (Throwable th) {
                    fibVar.d1 = fibVar.d1;
                    nm.h3(new bib(fibVar, mc7Var, b2));
                    throw th;
                }
        }
    }
}
