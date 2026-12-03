// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class nbf extends cgc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nbf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // cgc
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

    @Override // cgc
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

    @Override // cgc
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

    @Override // cgc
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

    @Override // cgc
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

    @Override // cgc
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

    @Override // cgc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // cgc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
