// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class sdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wdb b;
    public final /* synthetic */ lm7 c;

    public /* synthetic */ sdb(wdb wdbVar, lm7 lm7Var, byte b) {
        this.a = b;
        this.b = wdbVar;
        this.c = lm7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sdb sdbVar;
        byte b = this.a;
        lm7 lm7Var = this.c;
        wdb wdbVar = this.b;
        switch (b) {
            case 0:
                lm7Var.a(wdbVar.d1);
                return;
            default:
                wdbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        vdb vdbVar = wdbVar.d1;
                        if (vdbVar == null) {
                            vdbVar = new vdb();
                            wdbVar.d1 = vdbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(wdbVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            vdbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            vdbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        wdbVar.d1 = wdbVar.d1;
                        sdbVar = new sdb(wdbVar, lm7Var, b2);
                    } catch (Exception e) {
                        ve4.g(e, true);
                        wdbVar.d1 = wdbVar.d1;
                        sdbVar = new sdb(wdbVar, lm7Var, b2);
                    }
                    pl.e3(sdbVar);
                    return;
                } catch (Throwable th) {
                    wdbVar.d1 = wdbVar.d1;
                    pl.e3(new sdb(wdbVar, lm7Var, b2));
                    throw th;
                }
        }
    }
}
