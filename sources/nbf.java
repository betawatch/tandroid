// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nbf extends bgc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nbf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // bgc
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!rbf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!rbf.g) {
                    break;
                } else {
                    break;
                }
        }
        return rbf.o(j, obj);
    }

    @Override // bgc
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!rbf.g) {
                    rbf.j(obj, j, b);
                    break;
                } else {
                    rbf.h(j, obj, b);
                    break;
                }
            default:
                if (!rbf.g) {
                    rbf.j(obj, j, b);
                    break;
                } else {
                    rbf.h(j, obj, b);
                    break;
                }
        }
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
        switch (this.b) {
            case 0:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // bgc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!rbf.g) {
                    rbf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    rbf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!rbf.g) {
                    rbf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    rbf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // bgc
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (rbf.g) {
                    if (rbf.n(j, obj) == 0) {
                    }
                } else if (rbf.o(j, obj) == 0) {
                }
                break;
            default:
                if (rbf.g) {
                    if (rbf.n(j, obj) == 0) {
                    }
                } else if (rbf.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // bgc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // bgc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
