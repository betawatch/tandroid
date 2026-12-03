// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class rdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vdb b;
    public final /* synthetic */ km7 c;

    public /* synthetic */ rdb(vdb vdbVar, km7 km7Var, byte b) {
        this.a = b;
        this.b = vdbVar;
        this.c = km7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rdb rdbVar;
        byte b = this.a;
        km7 km7Var = this.c;
        vdb vdbVar = this.b;
        switch (b) {
            case 0:
                km7Var.a(vdbVar.d1);
                return;
            default:
                vdbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        udb udbVar = vdbVar.d1;
                        if (udbVar == null) {
                            udbVar = new udb();
                            vdbVar.d1 = udbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(vdbVar.L.getAbsolutePath());
                        int s = MediaController.s(mediaExtractor, false);
                        mediaExtractor.selectTrack(s);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(s);
                        if (trackFormat.containsKey("color-transfer")) {
                            udbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            udbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        vdbVar.d1 = vdbVar.d1;
                        rdbVar = new rdb(vdbVar, km7Var, b2);
                    } catch (Exception e) {
                        ue4.g(e, true);
                        vdbVar.d1 = vdbVar.d1;
                        rdbVar = new rdb(vdbVar, km7Var, b2);
                    }
                    ol.d3(rdbVar);
                    return;
                } catch (Throwable th) {
                    vdbVar.d1 = vdbVar.d1;
                    ol.d3(new rdb(vdbVar, km7Var, b2));
                    throw th;
                }
        }
    }
}
