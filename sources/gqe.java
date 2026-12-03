// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gqe extends bgc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gqe(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // bgc
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // bgc
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // bgc
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!uqe.g) {
                    uqe.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    uqe.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!uqe.g) {
                    uqe.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    uqe.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // bgc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!uqe.g) {
                    uqe.d(obj, j, b);
                    break;
                } else {
                    uqe.c(obj, j, b);
                    break;
                }
            default:
                if (!uqe.g) {
                    uqe.d(obj, j, b);
                    break;
                } else {
                    uqe.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // bgc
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

    @Override // bgc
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

    @Override // bgc
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!uqe.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!uqe.g) {
                    break;
                } else {
                    break;
                }
        }
        return uqe.k(obj, j);
    }
}
