// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class hpe extends ffc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hpe(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // ffc
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // ffc
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // ffc
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!vpe.g) {
                    vpe.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    vpe.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!vpe.g) {
                    vpe.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    vpe.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // ffc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!vpe.g) {
                    vpe.d(obj, j, b);
                    break;
                } else {
                    vpe.c(obj, j, b);
                    break;
                }
            default:
                if (!vpe.g) {
                    vpe.d(obj, j, b);
                    break;
                } else {
                    vpe.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // ffc
    public final void v(Object obj, long j, double d) {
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
    public final void w(Object obj, long j, float f) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
            case 0:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // ffc
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!vpe.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!vpe.g) {
                    break;
                } else {
                    break;
                }
        }
        return vpe.k(obj, j);
    }
}
