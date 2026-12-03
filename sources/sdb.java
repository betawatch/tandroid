// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                        int s = MediaController.s(mediaExtractor, false);
                        mediaExtractor.selectTrack(s);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(s);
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
                    ol.d3(sdbVar);
                    return;
                } catch (Throwable th) {
                    wdbVar.d1 = wdbVar.d1;
                    ol.d3(new sdb(wdbVar, lm7Var, b2));
                    throw th;
                }
        }
    }
}
