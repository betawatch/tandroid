// default package

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class abe extends bgc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ abe(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // bgc
    public final double A(Object obj, long j) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // bgc
    public final byte B(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!cbe.h) {
                    break;
                } else {
                    break;
                }
            default:
                if (!cbe.h) {
                    break;
                } else {
                    break;
                }
        }
        return cbe.n(j, obj);
    }

    @Override // bgc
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

    @Override // bgc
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

    @Override // bgc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!cbe.h) {
                    cbe.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    cbe.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!cbe.h) {
                    cbe.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    cbe.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // bgc
    public final boolean y(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (cbe.h) {
                    if (cbe.m(j, obj) == 0) {
                    }
                } else if (cbe.n(j, obj) == 0) {
                }
                break;
            default:
                if (cbe.h) {
                    if (cbe.m(j, obj) == 0) {
                    }
                } else if (cbe.n(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // bgc
    public final float z(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }
}
