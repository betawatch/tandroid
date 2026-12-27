// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class us3 implements vs3 {
    public long a;

    @Override // vs3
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
