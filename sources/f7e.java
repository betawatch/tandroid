// default package

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class f7e extends tcc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f7e(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // tcc
    public final double A(Object obj, long j) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // tcc
    public final byte B(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!h7e.h) {
                    break;
                } else {
                    break;
                }
            default:
                if (!h7e.h) {
                    break;
                } else {
                    break;
                }
        }
        return h7e.n(j, obj);
    }

    @Override // tcc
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

    @Override // tcc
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

    @Override // tcc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!h7e.h) {
                    h7e.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    h7e.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!h7e.h) {
                    h7e.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    h7e.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // tcc
    public final boolean y(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (h7e.h) {
                    if (h7e.m(j, obj) == 0) {
                    }
                } else if (h7e.n(j, obj) == 0) {
                }
                break;
            default:
                if (h7e.h) {
                    if (h7e.m(j, obj) == 0) {
                    }
                } else if (h7e.n(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // tcc
    public final float z(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }
}
