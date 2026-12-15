// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rue extends kkc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rue(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // kkc
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // kkc
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // kkc
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!fve.g) {
                    fve.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    fve.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!fve.g) {
                    fve.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    fve.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // kkc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!fve.g) {
                    fve.d(obj, j, b);
                    break;
                } else {
                    fve.c(obj, j, b);
                    break;
                }
            default:
                if (!fve.g) {
                    fve.d(obj, j, b);
                    break;
                } else {
                    fve.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // kkc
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

    @Override // kkc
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

    @Override // kkc
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!fve.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!fve.g) {
                    break;
                } else {
                    break;
                }
        }
        return fve.k(obj, j);
    }
}
