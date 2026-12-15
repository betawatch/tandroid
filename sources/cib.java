// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class cib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gib b;
    public final /* synthetic */ mb7 c;

    public /* synthetic */ cib(gib gibVar, mb7 mb7Var, byte b) {
        this.a = b;
        this.b = gibVar;
        this.c = mb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cib cibVar;
        byte b = this.a;
        mb7 mb7Var = this.c;
        gib gibVar = this.b;
        switch (b) {
            case 0:
                mb7Var.a(gibVar.d1);
                return;
            default:
                gibVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        fib fibVar = gibVar.d1;
                        if (fibVar == null) {
                            fibVar = new fib();
                            gibVar.d1 = fibVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(gibVar.L.getAbsolutePath());
                        int s = MediaController.s(mediaExtractor, false);
                        mediaExtractor.selectTrack(s);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(s);
                        if (trackFormat.containsKey("color-transfer")) {
                            fibVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            fibVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        gibVar.d1 = gibVar.d1;
                        cibVar = new cib(gibVar, mb7Var, b2);
                    } catch (Exception e) {
                        cg4.g(e, true);
                        gibVar.d1 = gibVar.d1;
                        cibVar = new cib(gibVar, mb7Var, b2);
                    }
                    bm.f3(cibVar);
                    return;
                } catch (Throwable th) {
                    gibVar.d1 = gibVar.d1;
                    bm.f3(new cib(gibVar, mb7Var, b2));
                    throw th;
                }
        }
    }
}
