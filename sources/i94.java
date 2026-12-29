// default package

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class i94 extends j94 {
    public final d57 Z;
    public final LogSessionId a0;
    public boolean b0;

    public i94(d57 d57Var, ui2 ui2Var, vy vyVar, LogSessionId logSessionId) {
        super(1, ui2Var, vyVar);
        this.Z = d57Var;
        this.a0 = logSessionId;
    }

    @Override // j94
    public final boolean L() {
        xb3 b = this.O.b();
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
                    b.b(d.limit());
                    b.c.put(d).flip();
                    vc3 vc3Var = this.P;
                    MediaCodec.BufferInfo bufferInfo = vc3Var.g(false) ? vc3Var.a : null;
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

    @Override // j94
    public final void M(et4 et4Var) {
        wyh.f(!U(et4Var));
        LogSessionId logSessionId = this.a0;
        d57 d57Var = this.Z;
        vc3 a = ((e43) d57Var.b).a(pe.d(et4Var), et4Var, null, false, logSessionId);
        d57Var.c = a.c();
        this.P = a;
    }

    @Override // j94
    public final boolean U(et4 et4Var) {
        return Objects.equals(et4Var.t, "audio/raw") && lbf.P(et4Var.Q);
    }

    @Override // ui0
    public final String i() {
        return "ExoAssetLoaderAudioRenderer";
    }
}
