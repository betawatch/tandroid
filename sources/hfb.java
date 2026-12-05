// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class hfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lfb b;
    public final /* synthetic */ wm7 c;

    public /* synthetic */ hfb(lfb lfbVar, wm7 wm7Var, byte b) {
        this.a = b;
        this.b = lfbVar;
        this.c = wm7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hfb hfbVar;
        byte b = this.a;
        wm7 wm7Var = this.c;
        lfb lfbVar = this.b;
        switch (b) {
            case 0:
                wm7Var.a(lfbVar.d1);
                return;
            default:
                lfbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        kfb kfbVar = lfbVar.d1;
                        if (kfbVar == null) {
                            kfbVar = new kfb();
                            lfbVar.d1 = kfbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(lfbVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            kfbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            kfbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        lfbVar.d1 = lfbVar.d1;
                        hfbVar = new hfb(lfbVar, wm7Var, b2);
                    } catch (Exception e) {
                        ef4.g(e, true);
                        lfbVar.d1 = lfbVar.d1;
                        hfbVar = new hfb(lfbVar, wm7Var, b2);
                    }
                    pl.e3(hfbVar);
                    return;
                } catch (Throwable th) {
                    lfbVar.d1 = lfbVar.d1;
                    pl.e3(new hfb(lfbVar, wm7Var, b2));
                    throw th;
                }
        }
    }
}
