// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public interface k07 {
    void c(int i, i93 i93Var, long j, int i2);

    void e(int i, int i2, int i3, long j);

    void f(int i);

    void flush();

    void g();

    ByteBuffer getInputBuffer(int i);

    ByteBuffer getOutputBuffer(int i);

    MediaFormat getOutputFormat();

    boolean h(oo4 oo4Var);

    void i(int i, long j);

    int j();

    int k(MediaCodec.BufferInfo bufferInfo);

    void l(bcc bccVar);

    void m(int i);

    void n(Surface surface);

    void o(ArrayList arrayList);

    void p(b17 b17Var, Handler handler);

    void q(ArrayList arrayList);

    void release();

    void setParameters(Bundle bundle);
}
