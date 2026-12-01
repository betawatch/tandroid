// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class naf extends ffc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ naf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // ffc
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!raf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!raf.g) {
                    break;
                } else {
                    break;
                }
        }
        return raf.o(j, obj);
    }

    @Override // ffc
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!raf.g) {
                    raf.j(obj, j, b);
                    break;
                } else {
                    raf.h(j, obj, b);
                    break;
                }
            default:
                if (!raf.g) {
                    raf.j(obj, j, b);
                    break;
                } else {
                    raf.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // ffc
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

    @Override // ffc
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

    @Override // ffc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!raf.g) {
                    raf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    raf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!raf.g) {
                    raf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    raf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // ffc
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (raf.g) {
                    if (raf.n(j, obj) == 0) {
                    }
                } else if (raf.o(j, obj) == 0) {
                }
                break;
            default:
                if (raf.g) {
                    if (raf.n(j, obj) == 0) {
                    }
                } else if (raf.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // ffc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // ffc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
