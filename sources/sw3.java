// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class sw3 implements m28 {
    public final int a;
    public final File b;
    public hh7 c;
    public final qw3 d;
    public final rw3 e;
    public final pw3 f;

    public sw3(int i, vqb vqbVar, File file, qw3 qw3Var, rw3 rw3Var, pw3 pw3Var) {
        this.a = i;
        this.b = file;
        this.d = qw3Var;
        this.e = rw3Var;
        this.f = pw3Var;
        if (this.c != null) {
            return;
        }
        q28.f(i).a(this, q28.c2);
        q28.f(i).a(this, q28.d2);
        q28.f(i).a(this, q28.e2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new hh7(i, tL_message, null, false, false);
        vqbVar.s(new dq3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        q28.f(i).n(this, q28.c2);
        q28.f(i).n(this, q28.d2);
        q28.f(i).n(this, q28.e2);
        if (z) {
            MediaController.x().c(this.c);
        }
        this.c = null;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.c2) {
            return;
        }
        if (i != q28.d2) {
            if (i == q28.e2 && ((hh7) objArr[0]) == this.c) {
                a(false);
                try {
                    File file = this.b;
                    if (file != null) {
                        file.delete();
                    }
                } catch (Exception unused) {
                }
                this.f.run();
                return;
            }
            return;
        }
        if (((hh7) objArr[0]) == this.c) {
            ((Long) objArr[2]).getClass();
            long longValue = ((Long) objArr[3]).longValue();
            Float f = (Float) objArr[4];
            f.getClass();
            this.e.a(f);
            if (longValue > 0) {
                this.d.run();
                VideoEncodingService videoEncodingService = VideoEncodingService.e;
                if (videoEncodingService != null) {
                    videoEncodingService.stopSelf();
                }
                a(false);
            }
        }
    }
}
