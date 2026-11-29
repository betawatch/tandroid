// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f8f extends edc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f8f(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // edc
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!j8f.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!j8f.g) {
                    break;
                } else {
                    break;
                }
        }
        return j8f.o(j, obj);
    }

    @Override // edc
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!j8f.g) {
                    j8f.j(obj, j, b);
                    break;
                } else {
                    j8f.h(j, obj, b);
                    break;
                }
            default:
                if (!j8f.g) {
                    j8f.j(obj, j, b);
                    break;
                } else {
                    j8f.h(j, obj, b);
                    break;
                }
        }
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
        switch (this.b) {
            case 0:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // edc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!j8f.g) {
                    j8f.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    j8f.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!j8f.g) {
                    j8f.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    j8f.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // edc
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (j8f.g) {
                    if (j8f.n(j, obj) == 0) {
                    }
                } else if (j8f.o(j, obj) == 0) {
                }
                break;
            default:
                if (j8f.g) {
                    if (j8f.n(j, obj) == 0) {
                    }
                } else if (j8f.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // edc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // edc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
