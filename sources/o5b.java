// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class o5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s5b b;
    public final /* synthetic */ w57 c;

    public /* synthetic */ o5b(s5b s5bVar, w57 w57Var, byte b) {
        this.a = b;
        this.b = s5bVar;
        this.c = w57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o5b o5bVar;
        byte b = this.a;
        w57 w57Var = this.c;
        s5b s5bVar = this.b;
        switch (b) {
            case 0:
                w57Var.a(s5bVar.d1);
                return;
            default:
                s5bVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        r5b r5bVar = s5bVar.d1;
                        if (r5bVar == null) {
                            r5bVar = new r5b();
                            s5bVar.d1 = r5bVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(s5bVar.L.getAbsolutePath());
                        int r = MediaController.r(mediaExtractor, false);
                        mediaExtractor.selectTrack(r);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
                        if (trackFormat.containsKey("color-transfer")) {
                            r5bVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            r5bVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        s5bVar.d1 = s5bVar.d1;
                        o5bVar = new o5b(s5bVar, w57Var, b2);
                    } catch (Exception e) {
                        xc4.g(e, true);
                        s5bVar.d1 = s5bVar.d1;
                        o5bVar = new o5b(s5bVar, w57Var, b2);
                    }
                    pm.h3(o5bVar);
                    return;
                } catch (Throwable th) {
                    s5bVar.d1 = s5bVar.d1;
                    pm.h3(new o5b(s5bVar, w57Var, b2));
                    throw th;
                }
        }
    }
}
