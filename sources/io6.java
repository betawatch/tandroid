// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public interface io6 {
    void c(int i, m33 m33Var, long j, int i2);

    void d(int i, int i2, int i3, long j);

    void e(int i);

    void f();

    void flush();

    void g(int i, long j);

    ByteBuffer getInputBuffer(int i);

    ByteBuffer getOutputBuffer(int i);

    MediaFormat getOutputFormat();

    int h();

    int i(MediaCodec.BufferInfo bufferInfo);

    boolean j(se3 se3Var);

    void k(iye iyeVar);

    void l(int i);

    void m(Surface surface);

    void n(ArrayList arrayList);

    void o(zo6 zo6Var, Handler handler);

    void p(ArrayList arrayList);

    void release();

    void setParameters(Bundle bundle);
}
