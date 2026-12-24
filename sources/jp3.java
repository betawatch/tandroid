// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jp3 implements kp3 {
    public long a;

    @Override // kp3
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
