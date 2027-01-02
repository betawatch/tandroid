// default package

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class p54 extends q54 {
    public final yy6 Z;
    public final LogSessionId a0;
    public boolean b0;

    public p54(yy6 yy6Var, mg2 mg2Var, qy qyVar, LogSessionId logSessionId) {
        super(1, mg2Var, qyVar);
        this.Z = yy6Var;
        this.a0 = logSessionId;
    }

    @Override // q54
    public final boolean L() {
        d93 b = this.O.b();
        if (b != null) {
            if (!this.b0) {
                if (this.P.e()) {
                    ByteBuffer byteBuffer = b.c;
                    byteBuffer.getClass();
                    byteBuffer.limit(0);
                    b.addFlag(4);
                    this.Q = this.O.g();
                    return false;
                }
                ByteBuffer d = this.P.d();
                if (d != null) {
                    b.c(d.limit());
                    b.c.put(d).flip();
                    ba3 ba3Var = this.P;
                    MediaCodec.BufferInfo bufferInfo = ba3Var.g(false) ? ba3Var.a : null;
                    bufferInfo.getClass();
                    b.e = bufferInfo.presentationTimeUs;
                    b.setFlags(bufferInfo.flags);
                    this.P.j();
                    this.b0 = true;
                }
            }
            if (this.O.g()) {
                this.b0 = false;
                return true;
            }
        }
        return false;
    }

    @Override // q54
    public final void M(wo4 wo4Var) {
        d7i.f(!U(wo4Var));
        LogSessionId logSessionId = this.a0;
        yy6 yy6Var = this.Z;
        ba3 a = ((m13) yy6Var.b).a(re.d(wo4Var), wo4Var, null, false, logSessionId);
        yy6Var.c = a.c();
        this.P = a;
    }

    @Override // q54
    public final boolean U(wo4 wo4Var) {
        return Objects.equals(wo4Var.t, "audio/raw") && ojf.P(wo4Var.Q);
    }

    @Override // ni0
    public final String j() {
        return "ExoAssetLoaderAudioRenderer";
    }
}
