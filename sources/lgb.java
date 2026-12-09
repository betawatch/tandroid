// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class lgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pgb b;
    public final /* synthetic */ io7 c;

    public /* synthetic */ lgb(pgb pgbVar, io7 io7Var, byte b) {
        this.a = b;
        this.b = pgbVar;
        this.c = io7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lgb lgbVar;
        byte b = this.a;
        io7 io7Var = this.c;
        pgb pgbVar = this.b;
        switch (b) {
            case 0:
                io7Var.a(pgbVar.d1);
                return;
            default:
                pgbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        ogb ogbVar = pgbVar.d1;
                        if (ogbVar == null) {
                            ogbVar = new ogb();
                            pgbVar.d1 = ogbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(pgbVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            ogbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            ogbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        pgbVar.d1 = pgbVar.d1;
                        lgbVar = new lgb(pgbVar, io7Var, b2);
                    } catch (Exception e) {
                        mf4.g(e, true);
                        pgbVar.d1 = pgbVar.d1;
                        lgbVar = new lgb(pgbVar, io7Var, b2);
                    }
                    bm.f3(lgbVar);
                    return;
                } catch (Throwable th) {
                    pgbVar.d1 = pgbVar.d1;
                    bm.f3(new lgb(pgbVar, io7Var, b2));
                    throw th;
                }
        }
    }
}
