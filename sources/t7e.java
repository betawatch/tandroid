// default package

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class t7e extends edc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t7e(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // edc
    public final double A(Object obj, long j) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // edc
    public final byte B(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!v7e.h) {
                    break;
                } else {
                    break;
                }
            default:
                if (!v7e.h) {
                    break;
                } else {
                    break;
                }
        }
        return v7e.n(j, obj);
    }

    @Override // edc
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

    @Override // edc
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

    @Override // edc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!v7e.h) {
                    v7e.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    v7e.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!v7e.h) {
                    v7e.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    v7e.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // edc
    public final boolean y(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (v7e.h) {
                    if (v7e.m(j, obj) == 0) {
                    }
                } else if (v7e.n(j, obj) == 0) {
                }
                break;
            default:
                if (v7e.h) {
                    if (v7e.m(j, obj) == 0) {
                    }
                } else if (v7e.n(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // edc
    public final float z(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }
}
