// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class nab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rab b;
    public final /* synthetic */ sj7 c;

    public /* synthetic */ nab(rab rabVar, sj7 sj7Var, byte b) {
        this.a = b;
        this.b = rabVar;
        this.c = sj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nab nabVar;
        byte b = this.a;
        sj7 sj7Var = this.c;
        rab rabVar = this.b;
        switch (b) {
            case 0:
                sj7Var.a(rabVar.d1);
                return;
            default:
                rabVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        qab qabVar = rabVar.d1;
                        if (qabVar == null) {
                            qabVar = new qab();
                            rabVar.d1 = qabVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(rabVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            qabVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            qabVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        rabVar.d1 = rabVar.d1;
                        nabVar = new nab(rabVar, sj7Var, b2);
                    } catch (Exception e) {
                        yc4.g(e, true);
                        rabVar.d1 = rabVar.d1;
                        nabVar = new nab(rabVar, sj7Var, b2);
                    }
                    gl.d3(nabVar);
                    return;
                } catch (Throwable th) {
                    rabVar.d1 = rabVar.d1;
                    gl.d3(new nab(rabVar, sj7Var, b2));
                    throw th;
                }
        }
    }
}
