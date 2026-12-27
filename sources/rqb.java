// default package

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class rqb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vqb b;
    public final /* synthetic */ sh7 c;

    public /* synthetic */ rqb(vqb vqbVar, sh7 sh7Var, byte b) {
        this.a = b;
        this.b = vqbVar;
        this.c = sh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rqb rqbVar;
        byte b = this.a;
        sh7 sh7Var = this.c;
        vqb vqbVar = this.b;
        switch (b) {
            case 0:
                sh7Var.a(vqbVar.d1);
                return;
            default:
                vqbVar.getClass();
                byte b2 = 0;
                try {
                    try {
                        uqb uqbVar = vqbVar.d1;
                        if (uqbVar == null) {
                            uqbVar = new uqb();
                            vqbVar.d1 = uqbVar;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(vqbVar.L.getAbsolutePath());
                        int r = MediaController.r(mediaExtractor, false);
                        mediaExtractor.selectTrack(r);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
                        if (trackFormat.containsKey("color-transfer")) {
                            uqbVar.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            uqbVar.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        vqbVar.d1 = vqbVar.d1;
                        rqbVar = new rqb(vqbVar, sh7Var, b2);
                    } catch (Exception e) {
                        lk4.g(e, true);
                        vqbVar.d1 = vqbVar.d1;
                        rqbVar = new rqb(vqbVar, sh7Var, b2);
                    }
                    an.h3(rqbVar);
                    return;
                } catch (Throwable th) {
                    vqbVar.d1 = vqbVar.d1;
                    an.h3(new rqb(vqbVar, sh7Var, b2));
                    throw th;
                }
        }
    }
}
