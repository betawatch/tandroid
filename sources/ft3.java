// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ft3 implements tw7 {
    public final int a;
    public final File b;
    public fc7 c;
    public final dt3 d;
    public final et3 e;
    public final ct3 f;

    public ft3(int i, hkb hkbVar, File file, dt3 dt3Var, et3 et3Var, ct3 ct3Var) {
        this.a = i;
        this.b = file;
        this.d = dt3Var;
        this.e = et3Var;
        this.f = ct3Var;
        if (this.c != null) {
            return;
        }
        xw7.f(i).a(this, xw7.c2);
        xw7.f(i).a(this, xw7.d2);
        xw7.f(i).a(this, xw7.e2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new fc7(i, tL_message, null, false, false);
        hkbVar.s(new zh3(this, (byte) 5));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        xw7.f(i).n(this, xw7.c2);
        xw7.f(i).n(this, xw7.d2);
        xw7.f(i).n(this, xw7.e2);
        if (z) {
            MediaController.y().c(this.c);
        }
        this.c = null;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.c2) {
            return;
        }
        if (i != xw7.d2) {
            if (i == xw7.e2 && ((fc7) objArr[0]) == this.c) {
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
        if (((fc7) objArr[0]) == this.c) {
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
