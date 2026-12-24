// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class dkb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hkb b;
    public final /* synthetic */ qc7 c;

    public /* synthetic */ dkb(hkb hkbVar, qc7 qc7Var, byte b) {
        this.a = b;
        this.b = hkbVar;
        this.c = qc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dkb dkbVar;
        byte b = this.a;
        qc7 qc7Var = this.c;
        hkb hkbVar = this.b;
        switch (b) {
            case 0:
                qc7Var.a(hkbVar.d1);
                return;
            default:
                hkbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        gkb gkbVar = hkbVar.d1;
                        if (gkbVar == null) {
                            gkbVar = new gkb();
                            hkbVar.d1 = gkbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(hkbVar.L.getAbsolutePath());
                        int s = MediaController.s(mediaExtractor, false);
                        mediaExtractor.selectTrack(s);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(s);
                        if (trackFormat.containsKey("color-transfer")) {
                            gkbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            gkbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        hkbVar.d1 = hkbVar.d1;
                        dkbVar = new dkb(hkbVar, qc7Var, b2);
                    } catch (Exception e) {
                        zf4.g(e, true);
                        hkbVar.d1 = hkbVar.d1;
                        dkbVar = new dkb(hkbVar, qc7Var, b2);
                    }
                    bm.g3(dkbVar);
                    return;
                } catch (Throwable th) {
                    hkbVar.d1 = hkbVar.d1;
                    bm.g3(new dkb(hkbVar, qc7Var, b2));
                    throw th;
                }
        }
    }
}
