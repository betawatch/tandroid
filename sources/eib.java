// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class eib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iib b;
    public final /* synthetic */ ob7 c;

    public /* synthetic */ eib(iib iibVar, ob7 ob7Var, byte b) {
        this.a = b;
        this.b = iibVar;
        this.c = ob7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        eib eibVar;
        byte b = this.a;
        ob7 ob7Var = this.c;
        iib iibVar = this.b;
        switch (b) {
            case 0:
                ob7Var.a(iibVar.d1);
                return;
            default:
                iibVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        hib hibVar = iibVar.d1;
                        if (hibVar == null) {
                            hibVar = new hib();
                            iibVar.d1 = hibVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(iibVar.L.getAbsolutePath());
                        int s = MediaController.s(mediaExtractor, false);
                        mediaExtractor.selectTrack(s);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(s);
                        if (trackFormat.containsKey("color-transfer")) {
                            hibVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            hibVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        iibVar.d1 = iibVar.d1;
                        eibVar = new eib(iibVar, ob7Var, b2);
                    } catch (Exception e) {
                        cg4.g(e, true);
                        iibVar.d1 = iibVar.d1;
                        eibVar = new eib(iibVar, ob7Var, b2);
                    }
                    bm.f3(eibVar);
                    return;
                } catch (Throwable th) {
                    iibVar.d1 = iibVar.d1;
                    bm.f3(new eib(iibVar, ob7Var, b2));
                    throw th;
                }
        }
    }
}
