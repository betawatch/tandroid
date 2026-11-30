// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class t7f extends tcc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t7f(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // tcc
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!x7f.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!x7f.g) {
                    break;
                } else {
                    break;
                }
        }
        return x7f.o(j, obj);
    }

    @Override // tcc
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!x7f.g) {
                    x7f.j(obj, j, b);
                    break;
                } else {
                    x7f.h(j, obj, b);
                    break;
                }
            default:
                if (!x7f.g) {
                    x7f.j(obj, j, b);
                    break;
                } else {
                    x7f.h(j, obj, b);
                    break;
                }
        }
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
        switch (this.b) {
            case 0:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // tcc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!x7f.g) {
                    x7f.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    x7f.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!x7f.g) {
                    x7f.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    x7f.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // tcc
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (x7f.g) {
                    if (x7f.n(j, obj) == 0) {
                    }
                } else if (x7f.o(j, obj) == 0) {
                }
                break;
            default:
                if (x7f.g) {
                    if (x7f.n(j, obj) == 0) {
                    }
                } else if (x7f.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // tcc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // tcc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
