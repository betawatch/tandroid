// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tdf extends iic {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tdf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // iic
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!xdf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!xdf.g) {
                    break;
                } else {
                    break;
                }
        }
        return xdf.o(j, obj);
    }

    @Override // iic
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!xdf.g) {
                    xdf.j(obj, j, b);
                    break;
                } else {
                    xdf.h(j, obj, b);
                    break;
                }
            default:
                if (!xdf.g) {
                    xdf.j(obj, j, b);
                    break;
                } else {
                    xdf.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // iic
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

    @Override // iic
    public final void n(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // iic
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!xdf.g) {
                    xdf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    xdf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!xdf.g) {
                    xdf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    xdf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // iic
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (xdf.g) {
                    if (xdf.n(j, obj) == 0) {
                    }
                } else if (xdf.o(j, obj) == 0) {
                }
                break;
            default:
                if (xdf.g) {
                    if (xdf.n(j, obj) == 0) {
                    }
                } else if (xdf.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // iic
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // iic
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
