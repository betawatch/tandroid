// default package

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uz implements qz6 {
    public static final ArrayDeque h = new ArrayDeque();
    public static final Object n = new Object();
    public final MediaCodec a;
    public final HandlerThread b;
    public c1 c;
    public final AtomicReference d;
    public final ew2 e;
    public boolean f;

    public uz(MediaCodec mediaCodec, HandlerThread handlerThread) {
        ew2 ew2Var = new ew2();
        this.a = mediaCodec;
        this.b = handlerThread;
        this.e = ew2Var;
        this.d = new AtomicReference();
    }

    public static tz a() {
        ArrayDeque arrayDeque = h;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new tz();
            }
            return (tz) arrayDeque.removeFirst();
        }
    }

    public static void b(tz tzVar) {
        ArrayDeque arrayDeque = h;
        synchronized (arrayDeque) {
            arrayDeque.add(tzVar);
        }
    }

    @Override // qz6
    public final void c(int i, y83 y83Var, long j, int i2) {
        d1();
        tz a = a();
        a.a = i;
        a.b = 0;
        a.d = j;
        a.e = i2;
        MediaCodec.CryptoInfo cryptoInfo = a.c;
        cryptoInfo.numSubSamples = y83Var.f;
        int[] iArr = y83Var.d;
        int[] iArr2 = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArr2 == null || iArr2.length < iArr.length) {
                iArr2 = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArr2;
        int[] iArr3 = y83Var.e;
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 != null) {
            if (iArr4 == null || iArr4.length < iArr3.length) {
                iArr4 = Arrays.copyOf(iArr3, iArr3.length);
            } else {
                System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArr4;
        byte[] bArr = y83Var.b;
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
        byte[] bArr3 = y83Var.a;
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
        cryptoInfo.mode = y83Var.c;
        if (Build.VERSION.SDK_INT >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(y83Var.g, y83Var.h));
        }
        c1 c1Var = this.c;
        String str = ufe.a;
        c1Var.obtainMessage(2, a).sendToTarget();
    }

    @Override // qz6
    public final void d1() {
        RuntimeException runtimeException = (RuntimeException) this.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // qz6
    public final void flush() {
        if (this.f) {
            try {
                c1 c1Var = this.c;
                c1Var.getClass();
                c1Var.removeCallbacksAndMessages(null);
                ew2 ew2Var = this.e;
                ew2Var.d();
                c1 c1Var2 = this.c;
                c1Var2.getClass();
                c1Var2.obtainMessage(3).sendToTarget();
                ew2Var.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                pfa.r(e);
            }
        }
    }

    @Override // qz6
    public final void h(int i, int i2, int i3, long j) {
        d1();
        tz a = a();
        a.a = i;
        a.b = i2;
        a.d = j;
        a.e = i3;
        c1 c1Var = this.c;
        String str = ufe.a;
        c1Var.obtainMessage(1, a).sendToTarget();
    }

    @Override // qz6
    public final void setParameters(Bundle bundle) {
        d1();
        c1 c1Var = this.c;
        String str = ufe.a;
        c1Var.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // qz6
    public final void shutdown() {
        if (this.f) {
            flush();
            this.b.quit();
        }
        this.f = false;
    }

    @Override // qz6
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
