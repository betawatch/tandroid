// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ts3 implements us3 {
    public long a;

    @Override // us3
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
