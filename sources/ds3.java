// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ds3 implements zr7 {
    public final int a;
    public final File b;
    public s87 c;
    public final bs3 d;
    public final cs3 e;
    public final as3 f;

    public ds3(int i, vdb vdbVar, File file, bs3 bs3Var, cs3 cs3Var, as3 as3Var) {
        this.a = i;
        this.b = file;
        this.d = bs3Var;
        this.e = cs3Var;
        this.f = as3Var;
        if (this.c != null) {
            return;
        }
        ds7.f(i).a(this, ds7.a2);
        ds7.f(i).a(this, ds7.b2);
        ds7.f(i).a(this, ds7.c2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new s87(i, tL_message, null, false, false);
        vdbVar.s(new wl3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        ds7.f(i).n(this, ds7.a2);
        ds7.f(i).n(this, ds7.b2);
        ds7.f(i).n(this, ds7.c2);
        if (z) {
            MediaController.y().d(this.c);
        }
        this.c = null;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.a2) {
            return;
        }
        if (i != ds7.b2) {
            if (i == ds7.c2 && ((s87) objArr[0]) == this.c) {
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
        if (((s87) objArr[0]) == this.c) {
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
