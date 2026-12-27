// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public interface oz6 {
    void c(int i, y83 y83Var, long j, int i2);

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

    boolean n(gk3 gk3Var);

    void o(vtd vtdVar);

    void p(int i);

    void q(Surface surface);

    void r(ArrayList arrayList);

    void release();

    void s(f07 f07Var, Handler handler);

    void setParameters(Bundle bundle);

    void t(ArrayList arrayList);
}
