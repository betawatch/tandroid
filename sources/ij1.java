// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ij1 extends xg0 {
    public sr5 i;
    public sr5 j;

    @Override // xg0
    public final h40 a(h40 h40Var) {
        sr5 sr5Var = this.i;
        if (sr5Var == null) {
            return h40.e;
        }
        int i = h40Var.c;
        int i2 = h40Var.b;
        if (!pjf.P(i)) {
            throw new k40(h40Var);
        }
        int i3 = sr5Var.b;
        boolean z = i2 != i3;
        int i4 = 0;
        while (i4 < i3) {
            int b = sr5Var.b(i4);
            if (b >= i2) {
                throw new k40("Channel map (" + sr5Var + ") trying to access non-existent input channel.", h40Var);
            }
            z |= b != i4;
            i4++;
        }
        return z ? new h40(h40Var.a, i3, h40Var.c) : h40.e;
    }

    @Override // xg0
    public final void b() {
        this.j = this.i;
    }

    @Override // l40
    public final void g(ByteBuffer byteBuffer) {
        sr5 sr5Var = this.j;
        sr5Var.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer l = l(((limit - position) / this.b.d) * this.c.d);
        while (position < limit) {
            for (int i = 0; i < sr5Var.b; i++) {
                int w = (pjf.w(this.b.c) * sr5Var.b(i)) + position;
                int i2 = this.b.c;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 21) {
                                if (i2 != 22) {
                                    if (i2 != 268435456) {
                                        if (i2 != 1342177280) {
                                            if (i2 != 1610612736) {
                                                if (i2 != 1879048192) {
                                                    if (i2 != 1895825408) {
                                                        if (i2 != 1912602624) {
                                                            scg.f(this.b.c, "Unexpected encoding: ");
                                                            return;
                                                        }
                                                    }
                                                }
                                                l.putDouble(byteBuffer.getDouble(w));
                                            }
                                        }
                                    }
                                }
                                l.putInt(byteBuffer.getInt(w));
                            }
                            ByteOrder order = byteBuffer.order();
                            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                            byte b = byteBuffer.get(order == byteOrder ? w : w + 2);
                            byte b2 = byteBuffer.get(w + 1);
                            if (byteBuffer.order() == byteOrder) {
                                w += 2;
                            }
                            int i3 = ((((b << 24) & (-16777216)) | ((b2 << 16) & 16711680)) | ((byteBuffer.get(w) << 8) & 65280)) >> 8;
                            a7i.h(((-16777216) & i3) == 0 || (i3 & (-8388608)) == -8388608, "Value out of range of 24-bit integer: %s", Integer.toHexString(i3));
                            a7i.f(l.remaining() >= 3);
                            l.put((byte) (l.order() == byteOrder ? (i3 & 16711680) >> 16 : i3 & ws7.d4)).put((byte) ((65280 & i3) >> 8)).put((byte) (l.order() == byteOrder ? i3 & ws7.d4 : (i3 & 16711680) >> 16));
                        }
                        l.putFloat(byteBuffer.getFloat(w));
                    } else {
                        l.put(byteBuffer.get(w));
                    }
                }
                l.putShort(byteBuffer.getShort(w));
            }
            position += this.b.d;
        }
        byteBuffer.position(limit);
        l.flip();
    }

    @Override // xg0
    public final void k() {
        this.j = null;
        this.i = null;
    }
}
