// default package

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class cae extends hfc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cae(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // hfc
    public final double A(Object obj, long j) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // hfc
    public final byte B(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!eae.h) {
                    break;
                } else {
                    break;
                }
            default:
                if (!eae.h) {
                    break;
                } else {
                    break;
                }
        }
        return eae.n(j, obj);
    }

    @Override // hfc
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

    @Override // hfc
    public final void n(Object obj, long j, float f) {
        byte b = this.b;
        int floatToIntBits = Float.floatToIntBits(f);
        switch (b) {
            case 0:
                this.a.putInt(obj, j, floatToIntBits);
                break;
            default:
                this.a.putInt(obj, j, floatToIntBits);
                break;
        }
    }

    @Override // hfc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!eae.h) {
                    eae.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    eae.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!eae.h) {
                    eae.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    eae.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // hfc
    public final boolean y(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (eae.h) {
                    if (eae.m(j, obj) == 0) {
                    }
                } else if (eae.n(j, obj) == 0) {
                }
                break;
            default:
                if (eae.h) {
                    if (eae.m(j, obj) == 0) {
                    }
                } else if (eae.n(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // hfc
    public final float z(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }
}
