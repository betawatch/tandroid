// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.VideoEncodingService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class sq3 implements fq7 {
    public final int a;
    public final File b;
    public n57 c;
    public final qq3 d;
    public final rq3 e;
    public final pq3 f;

    public sq3(int i, s5b s5bVar, File file, qq3 qq3Var, rq3 rq3Var, pq3 pq3Var) {
        this.a = i;
        this.b = file;
        this.d = qq3Var;
        this.e = rq3Var;
        this.f = pq3Var;
        if (this.c != null) {
            return;
        }
        jq7.f(i).a(this, jq7.c2);
        jq7.f(i).a(this, jq7.d2);
        jq7.f(i).a(this, jq7.e2);
        lgc lgcVar = new lgc();
        lgcVar.id = 1;
        lgcVar.attachPath = file.getAbsolutePath();
        this.c = new n57(i, lgcVar, null, false, false);
        s5bVar.s(new ik3(this, (byte) 4));
    }

    public final void a(boolean z) {
        if (this.c == null) {
            return;
        }
        int i = this.a;
        jq7.f(i).n(this, jq7.c2);
        jq7.f(i).n(this, jq7.d2);
        jq7.f(i).n(this, jq7.e2);
        if (z) {
            MediaController.x().c(this.c);
        }
        this.c = null;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.c2) {
            return;
        }
        if (i != jq7.d2) {
            if (i == jq7.e2 && ((n57) objArr[0]) == this.c) {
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
        if (((n57) objArr[0]) == this.c) {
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
