// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class g2i extends i5f {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g2i(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // i5f
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!k2i.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!k2i.g) {
                    break;
                } else {
                    break;
                }
        }
        return k2i.o(j, obj);
    }

    @Override // i5f
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!k2i.g) {
                    k2i.j(obj, j, b);
                    break;
                } else {
                    k2i.h(j, obj, b);
                    break;
                }
            default:
                if (!k2i.g) {
                    k2i.j(obj, j, b);
                    break;
                } else {
                    k2i.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // i5f
    public final void m(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // i5f
    public final void n(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // i5f
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!k2i.g) {
                    k2i.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    k2i.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!k2i.g) {
                    k2i.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    k2i.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // i5f
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (k2i.g) {
                    if (k2i.n(j, obj) == 0) {
                    }
                } else if (k2i.o(j, obj) == 0) {
                }
                break;
            default:
                if (k2i.g) {
                    if (k2i.n(j, obj) == 0) {
                    }
                } else if (k2i.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // i5f
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // i5f
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
