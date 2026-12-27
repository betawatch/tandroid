// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public interface c07 {
    void c(int i, z83 z83Var, long j, int i2);

    void flush();

    ByteBuffer getInputBuffer(int i);

    ByteBuffer getOutputBuffer(int i);

    MediaFormat getOutputFormat();

    void h(int i, int i2, int i3, long j);

    void i(int i);

    void j();

    void k(int i, long j);

    int l();

    int m(MediaCodec.BufferInfo bufferInfo);

    boolean n(hk3 hk3Var);

    void o(fvd fvdVar);

    void p(int i);

    void q(Surface surface);

    void r(ArrayList arrayList);

    void release();

    void s(t07 t07Var, Handler handler);

    void setParameters(Bundle bundle);

    void t(ArrayList arrayList);
}
