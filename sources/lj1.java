// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class lj1 extends cg0 {
    public ns5 i;
    public ns5 j;

    @Override // n30
    public final void d(ByteBuffer byteBuffer) {
        ns5 ns5Var = this.j;
        ns5Var.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer l = l(((limit - position) / this.b.d) * this.c.d);
        while (position < limit) {
            for (int i = 0; i < ns5Var.b; i++) {
                int u = (wjc.u(this.b.c) * ns5Var.b(i)) + position;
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
                                                            b8d.g(this.b.c, "Unexpected encoding: ");
                                                            return;
                                                        }
                                                    }
                                                }
                                                l.putDouble(byteBuffer.getDouble(u));
                                            }
                                        }
                                    }
                                }
                                l.putInt(byteBuffer.getInt(u));
                            }
                            ByteOrder order = byteBuffer.order();
                            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                            byte b = byteBuffer.get(order == byteOrder ? u : u + 2);
                            byte b2 = byteBuffer.get(u + 1);
                            if (byteBuffer.order() == byteOrder) {
                                u += 2;
                            }
                            int i3 = ((((b << 24) & (-16777216)) | ((b2 << 16) & 16711680)) | ((byteBuffer.get(u) << 8) & 65280)) >> 8;
                            q4f.h(((-16777216) & i3) == 0 || (i3 & (-8388608)) == -8388608, "Value out of range of 24-bit integer: %s", Integer.toHexString(i3));
                            q4f.f(l.remaining() >= 3);
                            l.put((byte) (l.order() == byteOrder ? (i3 & 16711680) >> 16 : i3 & rt7.d4)).put((byte) ((65280 & i3) >> 8)).put((byte) (l.order() == byteOrder ? i3 & rt7.d4 : (i3 & 16711680) >> 16));
                        }
                        l.putFloat(byteBuffer.getFloat(u));
                    } else {
                        l.put(byteBuffer.get(u));
                    }
                }
                l.putShort(byteBuffer.getShort(u));
            }
            position += this.b.d;
        }
        byteBuffer.position(limit);
        l.flip();
    }

    @Override // cg0
    public final j30 h(j30 j30Var) {
        int i = j30Var.c;
        ns5 ns5Var = this.i;
        if (ns5Var == null) {
            return j30.e;
        }
        int i2 = j30Var.b;
        if (!wjc.N(i)) {
            throw new m30(j30Var);
        }
        int i3 = ns5Var.b;
        boolean z = i2 != i3;
        int i4 = 0;
        while (i4 < i3) {
            int b = ns5Var.b(i4);
            if (b >= i2) {
                throw new m30("Channel map (" + ns5Var + ") trying to access non-existent input channel.", j30Var);
            }
            z |= b != i4;
            i4++;
        }
        return z ? new j30(j30Var.a, i3, i) : j30.e;
    }

    @Override // cg0
    public final void i() {
        this.j = this.i;
    }

    @Override // cg0
    public final void k() {
        this.j = null;
        this.i = null;
    }
}
