// default package

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class nfe extends mkc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nfe(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // mkc
    public final double A(Object obj, long j) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // mkc
    public final byte B(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!pfe.h) {
                    break;
                } else {
                    break;
                }
            default:
                if (!pfe.h) {
                    break;
                } else {
                    break;
                }
        }
        return pfe.n(j, obj);
    }

    @Override // mkc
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

    @Override // mkc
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

    @Override // mkc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!pfe.h) {
                    pfe.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    pfe.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!pfe.h) {
                    pfe.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    pfe.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // mkc
    public final boolean y(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (pfe.h) {
                    if (pfe.m(j, obj) == 0) {
                    }
                } else if (pfe.n(j, obj) == 0) {
                }
                break;
            default:
                if (pfe.h) {
                    if (pfe.m(j, obj) == 0) {
                    }
                } else if (pfe.n(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // mkc
    public final float z(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }
}
