// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qk1 extends yg0 {
    public rz5 i;
    public rz5 j;

    @Override // yg0
    public final c40 a(c40 c40Var) {
        rz5 rz5Var = this.i;
        if (rz5Var == null) {
            return c40.e;
        }
        int i = c40Var.c;
        int i2 = c40Var.b;
        if (!ovc.P(i)) {
            throw new f40(c40Var);
        }
        int i3 = rz5Var.b;
        boolean z = i2 != i3;
        int i4 = 0;
        while (i4 < i3) {
            int b = rz5Var.b(i4);
            if (b >= i2) {
                throw new f40("Channel map (" + rz5Var + ") trying to access non-existent input channel.", c40Var);
            }
            z |= b != i4;
            i4++;
        }
        return z ? new c40(c40Var.a, i3, c40Var.c) : c40.e;
    }

    @Override // yg0
    public final void b() {
        this.j = this.i;
    }

    @Override // g40
    public final void f(ByteBuffer byteBuffer) {
        rz5 rz5Var = this.j;
        rz5Var.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer l = l(((limit - position) / this.b.d) * this.c.d);
        while (position < limit) {
            for (int i = 0; i < rz5Var.b; i++) {
                int w = (ovc.w(this.b.c) * rz5Var.b(i)) + position;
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
                                                            hpd.f(this.b.c, "Unexpected encoding: ");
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
                            nif.h(((-16777216) & i3) == 0 || (i3 & (-8388608)) == -8388608, "Value out of range of 24-bit integer: %s", Integer.toHexString(i3));
                            nif.f(l.remaining() >= 3);
                            l.put((byte) (l.order() == byteOrder ? (i3 & 16711680) >> 16 : i3 & v18.d4)).put((byte) ((65280 & i3) >> 8)).put((byte) (l.order() == byteOrder ? i3 & v18.d4 : (i3 & 16711680) >> 16));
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

    @Override // yg0
    public final void k() {
        this.j = null;
        this.i = null;
    }
}
