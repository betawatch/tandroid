// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class avf extends sic {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ avf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // sic
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // sic
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // sic
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!bvf.g) {
                    bvf.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    bvf.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!bvf.g) {
                    bvf.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    bvf.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // sic
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!bvf.g) {
                    bvf.d(obj, j, b);
                    break;
                } else {
                    bvf.c(obj, j, b);
                    break;
                }
            default:
                if (!bvf.g) {
                    bvf.d(obj, j, b);
                    break;
                } else {
                    bvf.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // sic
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

    @Override // sic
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

    @Override // sic
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!bvf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!bvf.g) {
                    break;
                } else {
                    break;
                }
        }
        return bvf.k(obj, j);
    }
}
