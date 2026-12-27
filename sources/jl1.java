// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jl1 extends wh0 {
    public q06 i;
    public q06 j;

    @Override // wh0
    public final b50 a(b50 b50Var) {
        q06 q06Var = this.i;
        if (q06Var == null) {
            return b50.e;
        }
        int i = b50Var.c;
        int i2 = b50Var.b;
        if (!ghe.P(i)) {
            throw new e50(b50Var);
        }
        int i3 = q06Var.b;
        boolean z = i2 != i3;
        int i4 = 0;
        while (i4 < i3) {
            int b = q06Var.b(i4);
            if (b >= i2) {
                throw new e50("Channel map (" + q06Var + ") trying to access non-existent input channel.", b50Var);
            }
            z |= b != i4;
            i4++;
        }
        return z ? new b50(b50Var.a, i3, b50Var.c) : b50.e;
    }

    @Override // wh0
    public final void b() {
        this.j = this.i;
    }

    @Override // f50
    public final void f(ByteBuffer byteBuffer) {
        q06 q06Var = this.j;
        q06Var.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer l = l(((limit - position) / this.b.d) * this.c.d);
        while (position < limit) {
            for (int i = 0; i < q06Var.b; i++) {
                int w = (ghe.w(this.b.c) * q06Var.b(i)) + position;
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
                                                            yaf.f(this.b.c, "Unexpected encoding: ");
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
                            i4h.h(((-16777216) & i3) == 0 || (i3 & (-8388608)) == -8388608, "Value out of range of 24-bit integer: %s", Integer.toHexString(i3));
                            i4h.f(l.remaining() >= 3);
                            l.put((byte) (l.order() == byteOrder ? (i3 & 16711680) >> 16 : i3 & e38.d4)).put((byte) ((65280 & i3) >> 8)).put((byte) (l.order() == byteOrder ? i3 & e38.d4 : (i3 & 16711680) >> 16));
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

    @Override // wh0
    public final void k() {
        this.j = null;
        this.i = null;
    }
}
