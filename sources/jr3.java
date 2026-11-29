// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class jr3 implements kp7 {
    public final int a;
    public final File b;
    public s67 c;
    public final hr3 d;
    public final ir3 e;
    public final gr3 f;

    public jr3(int i, zab zabVar, File file, hr3 hr3Var, ir3 ir3Var, gr3 gr3Var) {
        this.a = i;
        this.b = file;
        this.d = hr3Var;
        this.e = ir3Var;
        this.f = gr3Var;
        if (this.c != null) {
            return;
        }
        op7.f(i).a(this, op7.a2);
        op7.f(i).a(this, op7.b2);
        op7.f(i).a(this, op7.c2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new s67(i, tL_message, null, false, false);
        zabVar.s(new gl3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        op7.f(i).n(this, op7.a2);
        op7.f(i).n(this, op7.b2);
        op7.f(i).n(this, op7.c2);
        if (z) {
            MediaController.z().d(this.c);
        }
        this.c = null;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.a2) {
            return;
        }
        if (i != op7.b2) {
            if (i == op7.c2 && ((s67) objArr[0]) == this.c) {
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
        if (((s67) objArr[0]) == this.c) {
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
