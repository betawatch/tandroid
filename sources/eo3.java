// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class eo3 implements fo3 {
    public long a;

    @Override // fo3
    public final int c(int i, int i2, float[] fArr) {
        int nativeDecodeRead;
        long j = this.a;
        if (j == 0) {
            return 0;
        }
        nativeDecodeRead = DictationAsr.nativeDecodeRead(j, fArr, i, i2);
        return Math.max(0, nativeDecodeRead);
    }

    @Override // java.lang.AutoCloseable
    public final synchronized void close() {
        long j = this.a;
        if (j != 0) {
            DictationAsr.nativeDecodeClose(j);
            this.a = 0L;
        }
    }
}
