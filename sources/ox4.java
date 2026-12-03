// default package

import java.nio.ShortBuffer;
import org.telegram.messenger.video.AudioBufferConverter;
import org.telegram.messenger.video.AudioConversions;
import org.telegram.messenger.video.AudioDecoder;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ox4 extends g10 {
    public final AudioDecoder b;
    public final AudioBufferConverter c = new AudioBufferConverter();
    public long d;
    public int e;
    public int f;
    public int g;
    public int h;
    public ShortBuffer i;
    public boolean j;

    public ox4(String str) {
        this.b = new AudioDecoder(str);
    }

    @Override // g10
    public final short a() {
        if (!this.j) {
            el4.i("Audio input has no remaining value.");
            return (short) 0;
        }
        int i = this.f;
        if (i < this.e) {
            this.f = i + 1;
            return (short) 0;
        }
        f();
        ShortBuffer shortBuffer = this.i;
        short s = (shortBuffer == null || shortBuffer.remaining() <= 0) ? (short) 0 : this.i.get();
        f();
        ShortBuffer shortBuffer2 = this.i;
        if (shortBuffer2 != null && shortBuffer2.remaining() >= 1) {
            return s;
        }
        this.j = false;
        return s;
    }

    @Override // g10
    public final int b() {
        return this.b.getSampleRate();
    }

    @Override // g10
    public final boolean c() {
        return this.j;
    }

    @Override // g10
    public final void d() {
        this.i = null;
        this.j = false;
        AudioDecoder audioDecoder = this.b;
        audioDecoder.stop();
        audioDecoder.release();
    }

    @Override // g10
    public final void e(int i, int i2) {
        this.g = i;
        this.h = i2;
        this.j = true;
        this.b.start();
        this.e = AudioConversions.usToShorts(this.d, this.g, this.h);
        this.f = 0;
    }

    public final void f() {
        ShortBuffer shortBuffer = this.i;
        if (shortBuffer == null || shortBuffer.remaining() <= 0) {
            AudioDecoder audioDecoder = this.b;
            AudioDecoder.DecodedBufferData decode = audioDecoder.decode();
            if (decode.index < 0) {
                this.i = null;
                return;
            }
            this.i = this.c.convert(decode.byteBuffer.asShortBuffer(), audioDecoder.getSampleRate(), audioDecoder.getChannelCount(), this.g, this.h);
            audioDecoder.releaseOutputBuffer(decode.index);
        }
    }

    public ox4(String str, int i) {
        this.b = new AudioDecoder(str, i);
    }
}
