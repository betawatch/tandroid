// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public interface bt6 {
    void e(int i, b73 b73Var, long j, int i2);

    void flush();

    ByteBuffer getInputBuffer(int i);

    ByteBuffer getOutputBuffer(int i);

    MediaFormat getOutputFormat();

    void j(int i, int i2, int i3, long j);

    void k(int i);

    void l();

    void m(int i, long j);

    int n();

    int o(MediaCodec.BufferInfo bufferInfo);

    boolean p(v64 v64Var);

    void q(q1c q1cVar);

    void r(int i);

    void release();

    void s(Surface surface);

    void setParameters(Bundle bundle);

    void t(ArrayList arrayList);

    void u(st6 st6Var, Handler handler);

    void v(ArrayList arrayList);
}
