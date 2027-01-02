// default package

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class az implements ko6 {
    public static final ArrayDeque h = new ArrayDeque();
    public static final Object n = new Object();
    public final MediaCodec a;
    public final HandlerThread b;
    public c1 c;
    public final AtomicReference d;
    public final fr2 e;
    public boolean f;

    public az(MediaCodec mediaCodec, HandlerThread handlerThread) {
        fr2 fr2Var = new fr2();
        this.a = mediaCodec;
        this.b = handlerThread;
        this.e = fr2Var;
        this.d = new AtomicReference();
    }

    public static zy a() {
        ArrayDeque arrayDeque = h;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new zy();
            }
            return (zy) arrayDeque.removeFirst();
        }
    }

    public static void b(zy zyVar) {
        ArrayDeque arrayDeque = h;
        synchronized (arrayDeque) {
            arrayDeque.add(zyVar);
        }
    }

    @Override // ko6
    public final void c(int i, m33 m33Var, long j, int i2) {
        h();
        zy a = a();
        a.a = i;
        a.b = 0;
        a.d = j;
        a.e = i2;
        MediaCodec.CryptoInfo cryptoInfo = a.c;
        cryptoInfo.numSubSamples = m33Var.f;
        int[] iArr = m33Var.d;
        int[] iArr2 = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArr2 == null || iArr2.length < iArr.length) {
                iArr2 = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArr2;
        int[] iArr3 = m33Var.e;
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 != null) {
            if (iArr4 == null || iArr4.length < iArr3.length) {
                iArr4 = Arrays.copyOf(iArr3, iArr3.length);
            } else {
                System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArr4;
        byte[] bArr = m33Var.b;
        byte[] bArr2 = cryptoInfo.key;
        if (bArr != null) {
            if (bArr2 == null || bArr2.length < bArr.length) {
                bArr2 = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            }
        }
        bArr2.getClass();
        cryptoInfo.key = bArr2;
        byte[] bArr3 = m33Var.a;
        byte[] bArr4 = cryptoInfo.iv;
        if (bArr3 != null) {
            if (bArr4 == null || bArr4.length < bArr3.length) {
                bArr4 = Arrays.copyOf(bArr3, bArr3.length);
            } else {
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            }
        }
        bArr4.getClass();
        cryptoInfo.iv = bArr4;
        cryptoInfo.mode = m33Var.c;
        if (Build.VERSION.SDK_INT >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(m33Var.g, m33Var.h));
        }
        c1 c1Var = this.c;
        String str = ojf.a;
        c1Var.obtainMessage(2, a).sendToTarget();
    }

    @Override // ko6
    public final void d(int i, int i2, int i3, long j) {
        h();
        zy a = a();
        a.a = i;
        a.b = i2;
        a.d = j;
        a.e = i3;
        c1 c1Var = this.c;
        String str = ojf.a;
        c1Var.obtainMessage(1, a).sendToTarget();
    }

    @Override // ko6
    public final void flush() {
        if (this.f) {
            try {
                c1 c1Var = this.c;
                c1Var.getClass();
                c1Var.removeCallbacksAndMessages(null);
                fr2 fr2Var = this.e;
                fr2Var.d();
                c1 c1Var2 = this.c;
                c1Var2.getClass();
                c1Var2.obtainMessage(3).sendToTarget();
                fr2Var.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                d7a.q(e);
            }
        }
    }

    @Override // ko6
    public final void h() {
        RuntimeException runtimeException = (RuntimeException) this.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // ko6
    public final void setParameters(Bundle bundle) {
        h();
        c1 c1Var = this.c;
        String str = ojf.a;
        c1Var.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // ko6
    public final void shutdown() {
        if (this.f) {
            flush();
            this.b.quit();
        }
        this.f = false;
    }

    @Override // ko6
    public final void start() {
        if (this.f) {
            return;
        }
        HandlerThread handlerThread = this.b;
        handlerThread.start();
        this.c = new c1(this, handlerThread.getLooper(), (byte) 1);
        this.f = true;
    }
}
