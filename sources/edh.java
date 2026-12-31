// default package

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class edh extends dhf {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ edh(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // dhf
    public final double A(Object obj, long j) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // dhf
    public final byte B(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!gdh.h) {
                    break;
                } else {
                    break;
                }
            default:
                if (!gdh.h) {
                    break;
                } else {
                    break;
                }
        }
        return gdh.n(j, obj);
    }

    @Override // dhf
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

    @Override // dhf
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

    @Override // dhf
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!gdh.h) {
                    gdh.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    gdh.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!gdh.h) {
                    gdh.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    gdh.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // dhf
    public final boolean y(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (gdh.h) {
                    if (gdh.m(j, obj) == 0) {
                    }
                } else if (gdh.n(j, obj) == 0) {
                }
                break;
            default:
                if (gdh.h) {
                    if (gdh.m(j, obj) == 0) {
                    }
                } else if (gdh.n(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // dhf
    public final float z(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }
}
