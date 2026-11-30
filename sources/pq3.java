// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class pq3 implements hq7 {
    public final int a;
    public final File b;
    public a77 c;
    public final nq3 d;
    public final oq3 e;
    public final mq3 f;

    public pq3(int i, zbb zbbVar, File file, nq3 nq3Var, oq3 oq3Var, mq3 mq3Var) {
        this.a = i;
        this.b = file;
        this.d = nq3Var;
        this.e = oq3Var;
        this.f = mq3Var;
        if (this.c != null) {
            return;
        }
        lq7.f(i).a(this, lq7.a2);
        lq7.f(i).a(this, lq7.b2);
        lq7.f(i).a(this, lq7.c2);
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        tL_message.attachPath = file.getAbsolutePath();
        this.c = new a77(i, tL_message, null, false, false);
        zbbVar.s(new lk3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        lq7.f(i).n(this, lq7.a2);
        lq7.f(i).n(this, lq7.b2);
        lq7.f(i).n(this, lq7.c2);
        if (z) {
            MediaController.z().d(this.c);
        }
        this.c = null;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.a2) {
            return;
        }
        if (i != lq7.b2) {
            if (i == lq7.c2 && ((a77) objArr[0]) == this.c) {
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
        if (((a77) objArr[0]) == this.c) {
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
