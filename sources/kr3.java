// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class kr3 implements jr7 {
    public final int a;
    public final File b;
    public a87 c;
    public final ir3 d;
    public final jr3 e;
    public final hr3 f;

    public kr3(int i, cdb cdbVar, File file, ir3 ir3Var, jr3 jr3Var, hr3 hr3Var) {
        this.a = i;
        this.b = file;
        this.d = ir3Var;
        this.e = jr3Var;
        this.f = hr3Var;
        if (this.c != null) {
            return;
        }
        nr7.f(i).a(this, nr7.a2);
        nr7.f(i).a(this, nr7.b2);
        nr7.f(i).a(this, nr7.c2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new a87(i, tL_message, null, false, false);
        cdbVar.s(new dl3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        nr7.f(i).n(this, nr7.a2);
        nr7.f(i).n(this, nr7.b2);
        nr7.f(i).n(this, nr7.c2);
        if (z) {
            MediaController.z().d(this.c);
        }
        this.c = null;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.a2) {
            return;
        }
        if (i != nr7.b2) {
            if (i == nr7.c2 && ((a87) objArr[0]) == this.c) {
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
        if (((a87) objArr[0]) == this.c) {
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
