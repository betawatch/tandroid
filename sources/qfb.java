// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class qfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ufb b;
    public final /* synthetic */ cn7 c;

    public /* synthetic */ qfb(ufb ufbVar, cn7 cn7Var, byte b) {
        this.a = b;
        this.b = ufbVar;
        this.c = cn7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qfb qfbVar;
        byte b = this.a;
        cn7 cn7Var = this.c;
        ufb ufbVar = this.b;
        switch (b) {
            case 0:
                cn7Var.a(ufbVar.d1);
                return;
            default:
                ufbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        tfb tfbVar = ufbVar.d1;
                        if (tfbVar == null) {
                            tfbVar = new tfb();
                            ufbVar.d1 = tfbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(ufbVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            tfbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            tfbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        ufbVar.d1 = ufbVar.d1;
                        qfbVar = new qfb(ufbVar, cn7Var, b2);
                    } catch (Exception e) {
                        if4.g(e, true);
                        ufbVar.d1 = ufbVar.d1;
                        qfbVar = new qfb(ufbVar, cn7Var, b2);
                    }
                    ul.e3(qfbVar);
                    return;
                } catch (Throwable th) {
                    ufbVar.d1 = ufbVar.d1;
                    ul.e3(new qfb(ufbVar, cn7Var, b2));
                    throw th;
                }
        }
    }
}
