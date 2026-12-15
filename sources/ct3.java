// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ct3 implements qv7 {
    public final int a;
    public final File b;
    public db7 c;
    public final at3 d;
    public final bt3 e;
    public final zs3 f;

    public ct3(int i, iib iibVar, File file, at3 at3Var, bt3 bt3Var, zs3 zs3Var) {
        this.a = i;
        this.b = file;
        this.d = at3Var;
        this.e = bt3Var;
        this.f = zs3Var;
        if (this.c != null) {
            return;
        }
        uv7.f(i).a(this, uv7.c2);
        uv7.f(i).a(this, uv7.d2);
        uv7.f(i).a(this, uv7.e2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new db7(i, tL_message, null, false, false);
        iibVar.s(new bi3(this, (byte) 5));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        uv7.f(i).n(this, uv7.c2);
        uv7.f(i).n(this, uv7.d2);
        uv7.f(i).n(this, uv7.e2);
        if (z) {
            MediaController.y().c(this.c);
        }
        this.c = null;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.c2) {
            return;
        }
        if (i != uv7.d2) {
            if (i == uv7.e2 && ((db7) objArr[0]) == this.c) {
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
        if (((db7) objArr[0]) == this.c) {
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
