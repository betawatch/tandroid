package org.telegram.messenger.video;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class AudioBufferConverter {
    private static final int BYTES_PER_SHORT = 2;
    private static final String TAG = "AudioBufferConverter";
    private final b50 mRemixer;
    private final i50 mResampler;

    public AudioBufferConverter() {
        byte b = 17;
        this.mRemixer = new e4g(b);
        this.mResampler = new c5g(b);
    }

    private void checkChannels(int i, int i2) {
        if (i == 6 && (i2 == 1 || i2 == 2)) {
            return;
        }
        if (i != 1 && i != 2) {
            nhc.i(nk4.p(i, "Input channel count (", ") not supported."));
        } else {
            if (i2 == 1 || i2 == 2) {
                return;
            }
            nhc.i(nk4.p(i2, "Output channel count (", ") not supported."));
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
        return (int) Math.ceil((this.mRemixer.o(i, i3, i5) * i4) / i2);
    }

    public ShortBuffer convert(ShortBuffer shortBuffer, int i, int i2, int i3, int i4) {
        checkChannels(i2, i4);
        int o = this.mRemixer.o(shortBuffer.remaining(), i2, i4);
        ShortBuffer createBuffer = createBuffer(o);
        this.mRemixer.h(shortBuffer, i2, createBuffer, i4);
        createBuffer.rewind();
        ShortBuffer createBuffer2 = createBuffer(((int) Math.ceil((o * i3) / i)) + 10);
        this.mResampler.L(createBuffer, i, createBuffer2, i3, i4);
        createBuffer2.limit(createBuffer2.position());
        createBuffer2.rewind();
        return createBuffer2;
    }
}
