// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ns3 implements zu7 {
    public final int a;
    public final File b;
    public pa7 c;
    public final ls3 d;
    public final ms3 e;
    public final ks3 f;

    public ns3(int i, pgb pgbVar, File file, ls3 ls3Var, ms3 ms3Var, ks3 ks3Var) {
        this.a = i;
        this.b = file;
        this.d = ls3Var;
        this.e = ms3Var;
        this.f = ks3Var;
        if (this.c != null) {
            return;
        }
        dv7.f(i).a(this, dv7.c2);
        dv7.f(i).a(this, dv7.d2);
        dv7.f(i).a(this, dv7.e2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new pa7(i, tL_message, null, false, false);
        pgbVar.s(new gm3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        dv7.f(i).n(this, dv7.c2);
        dv7.f(i).n(this, dv7.d2);
        dv7.f(i).n(this, dv7.e2);
        if (z) {
            MediaController.z().d(this.c);
        }
        this.c = null;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.c2) {
            return;
        }
        if (i != dv7.d2) {
            if (i == dv7.e2 && ((pa7) objArr[0]) == this.c) {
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
        if (((pa7) objArr[0]) == this.c) {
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
