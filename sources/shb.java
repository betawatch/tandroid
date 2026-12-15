// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class shb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ whb b;
    public final /* synthetic */ lc7 c;

    public /* synthetic */ shb(whb whbVar, lc7 lc7Var, byte b) {
        this.a = b;
        this.b = whbVar;
        this.c = lc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        shb shbVar;
        byte b = this.a;
        lc7 lc7Var = this.c;
        whb whbVar = this.b;
        switch (b) {
            case 0:
                lc7Var.a(whbVar.d1);
                return;
            default:
                whbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        vhb vhbVar = whbVar.d1;
                        if (vhbVar == null) {
                            vhbVar = new vhb();
                            whbVar.d1 = vhbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(whbVar.L.getAbsolutePath());
                        int s = MediaController.s(mediaExtractor, false);
                        mediaExtractor.selectTrack(s);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(s);
                        if (trackFormat.containsKey("color-transfer")) {
                            vhbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            vhbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        whbVar.d1 = whbVar.d1;
                        shbVar = new shb(whbVar, lc7Var, b2);
                    } catch (Exception e) {
                        zf4.g(e, true);
                        whbVar.d1 = whbVar.d1;
                        shbVar = new shb(whbVar, lc7Var, b2);
                    }
                    bm.f3(shbVar);
                    return;
                } catch (Throwable th) {
                    whbVar.d1 = whbVar.d1;
                    bm.f3(new shb(whbVar, lc7Var, b2));
                    throw th;
                }
        }
    }
}
