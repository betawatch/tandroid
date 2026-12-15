package org.telegram.messenger.video;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class AudioBufferConverter {
    private static final int BYTES_PER_SHORT = 2;
    private static final String TAG = "AudioBufferConverter";
    private final r40 mRemixer;
    private final y40 mResampler;

    public AudioBufferConverter() {
        byte b = 17;
        this.mRemixer = new bm2(b);
        this.mResampler = new am5(b);
    }

    private void checkChannels(int i, int i2) {
        if (i == 6 && (i2 == 1 || i2 == 2)) {
            return;
        }
        if (i != 1 && i != 2) {
            pfc.g(jo4.n(i, "Input channel count (", ") not supported."));
        } else {
            if (i2 == 1 || i2 == 2) {
                return;
            }
            pfc.g(jo4.n(i2, "Output channel count (", ") not supported."));
        }
    }

    private ShortBuffer createBuffer(int i) {
        ShortBuffer asShortBuffer = ByteBuffer.allocateDirect(i << 1).order(ByteOrder.nativeOrder()).asShortBuffer();
        asShortBuffer.clear();
        asShortBuffer.limit(i);
        return asShortBuffer;
    }

    public int calculateRequiredOutputSize(int i, int i2, int i3, int i4, int i5) {
        checkChannels(i3, i5);
        return (int) Math.ceil((this.mRemixer.d1(i, i3, i5) * i4) / i2);
    }

    public ShortBuffer convert(ShortBuffer shortBuffer, int i, int i2, int i3, int i4) {
        checkChannels(i2, i4);
        int d1 = this.mRemixer.d1(shortBuffer.remaining(), i2, i4);
        ShortBuffer createBuffer = createBuffer(d1);
        this.mRemixer.U(shortBuffer, i2, createBuffer, i4);
        createBuffer.rewind();
        ShortBuffer createBuffer2 = createBuffer(((int) Math.ceil((d1 * i3) / i)) + 10);
        this.mResampler.h(createBuffer, i, createBuffer2, i3, i4);
        createBuffer2.limit(createBuffer2.position());
        createBuffer2.rewind();
        return createBuffer2;
    }
}
