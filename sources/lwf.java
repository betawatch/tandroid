// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lwf extends bkc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lwf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // bkc
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // bkc
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // bkc
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!mwf.g) {
                    mwf.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    mwf.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!mwf.g) {
                    mwf.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    mwf.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // bkc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!mwf.g) {
                    mwf.d(obj, j, b);
                    break;
                } else {
                    mwf.c(obj, j, b);
                    break;
                }
            default:
                if (!mwf.g) {
                    mwf.d(obj, j, b);
                    break;
                } else {
                    mwf.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // bkc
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

    @Override // bkc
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

    @Override // bkc
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!mwf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!mwf.g) {
                    break;
                } else {
                    break;
                }
        }
        return mwf.k(obj, j);
    }
}
