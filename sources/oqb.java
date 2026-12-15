// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class oqb implements zs6 {
    public final MediaCodec a;
    public final xo6 b;

    public oqb(MediaCodec mediaCodec, xo6 xo6Var) {
        this.a = mediaCodec;
        this.b = xo6Var;
        if (Build.VERSION.SDK_INT < 35 || xo6Var == null) {
            return;
        }
        xo6Var.a(mediaCodec);
    }

    @Override // zs6
    public final void e(int i, b73 b73Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, b73Var.i, j, i2);
    }

    @Override // zs6
    public final void flush() {
        this.a.flush();
    }

    @Override // zs6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // zs6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // zs6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // zs6
    public final void j(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // zs6
    public final void k(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // zs6
    public final void l() {
        this.a.detachOutputSurface();
    }

    @Override // zs6
    public final void m(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // zs6
    public final int n() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // zs6
    public final int o(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // zs6
    public final boolean p(t64 t64Var) {
        return false;
    }

    @Override // zs6
    public final void q(j1c j1cVar) {
        j1cVar.run();
    }

    @Override // zs6
    public final void r(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // zs6
    public final void release() {
        xo6 xo6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && xo6Var != null) {
                xo6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && xo6Var != null) {
                xo6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // zs6
    public final void s(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // zs6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // zs6
    public final void t(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // zs6
    public final void u(qt6 qt6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new my(this, qt6Var, (byte) 1), handler);
    }

    @Override // zs6
    public final void v(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }
}
