// default package

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dd4 extends ed4 {
    public final bb7 Z;
    public final LogSessionId a0;
    public boolean b0;

    public dd4(bb7 bb7Var, pl2 pl2Var, mz mzVar, LogSessionId logSessionId) {
        super(1, pl2Var, mzVar);
        this.Z = bb7Var;
        this.a0 = logSessionId;
    }

    @Override // ed4
    public final boolean L() {
        bf3 b = this.O.b();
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
                    zf3 zf3Var = this.P;
                    MediaCodec.BufferInfo bufferInfo = zf3Var.g(false) ? zf3Var.a : null;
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

    @Override // ed4
    public final void M(ix4 ix4Var) {
        alf.f(!U(ix4Var));
        LogSessionId logSessionId = this.a0;
        bb7 bb7Var = this.Z;
        zf3 b = ((j73) bb7Var.b).b(ue.d(ix4Var), ix4Var, null, false, logSessionId);
        bb7Var.c = b.c();
        this.P = b;
    }

    @Override // ed4
    public final boolean U(ix4 ix4Var) {
        return Objects.equals(ix4Var.t, "audio/raw") && ayc.P(ix4Var.Q);
    }

    @Override // qj0
    public final String i() {
        return "ExoAssetLoaderAudioRenderer";
    }
}
