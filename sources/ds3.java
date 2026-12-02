// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class ds3 implements as7 {
    public final int a;
    public final File b;
    public t87 c;
    public final bs3 d;
    public final cs3 e;
    public final as3 f;

    public ds3(int i, wdb wdbVar, File file, bs3 bs3Var, cs3 cs3Var, as3 as3Var) {
        this.a = i;
        this.b = file;
        this.d = bs3Var;
        this.e = cs3Var;
        this.f = as3Var;
        if (this.c != null) {
            return;
        }
        es7.f(i).a(this, es7.a2);
        es7.f(i).a(this, es7.b2);
        es7.f(i).a(this, es7.c2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new t87(i, tL_message, null, false, false);
        wdbVar.s(new wl3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        es7.f(i).n(this, es7.a2);
        es7.f(i).n(this, es7.b2);
        es7.f(i).n(this, es7.c2);
        if (z) {
            MediaController.y().d(this.c);
        }
        this.c = null;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.a2) {
            return;
        }
        if (i != es7.b2) {
            if (i == es7.c2 && ((t87) objArr[0]) == this.c) {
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
        if (((t87) objArr[0]) == this.c) {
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
