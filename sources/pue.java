// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pue extends ikc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pue(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // ikc
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // ikc
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // ikc
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!dve.g) {
                    dve.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    dve.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!dve.g) {
                    dve.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    dve.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // ikc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!dve.g) {
                    dve.d(obj, j, b);
                    break;
                } else {
                    dve.c(obj, j, b);
                    break;
                }
            default:
                if (!dve.g) {
                    dve.d(obj, j, b);
                    break;
                } else {
                    dve.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // ikc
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

    @Override // ikc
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

    @Override // ikc
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!dve.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!dve.g) {
                    break;
                } else {
                    break;
                }
        }
        return dve.k(obj, j);
    }
}
