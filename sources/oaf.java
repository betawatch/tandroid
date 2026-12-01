// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class oaf extends hfc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oaf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // hfc
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!saf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!saf.g) {
                    break;
                } else {
                    break;
                }
        }
        return saf.o(j, obj);
    }

    @Override // hfc
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!saf.g) {
                    saf.j(obj, j, b);
                    break;
                } else {
                    saf.h(j, obj, b);
                    break;
                }
            default:
                if (!saf.g) {
                    saf.j(obj, j, b);
                    break;
                } else {
                    saf.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // hfc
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

    @Override // hfc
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

    @Override // hfc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!saf.g) {
                    saf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    saf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!saf.g) {
                    saf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    saf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // hfc
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (saf.g) {
                    if (saf.n(j, obj) == 0) {
                    }
                } else if (saf.o(j, obj) == 0) {
                }
                break;
            default:
                if (saf.g) {
                    if (saf.n(j, obj) == 0) {
                    }
                } else if (saf.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // hfc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // hfc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
