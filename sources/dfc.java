// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dfc extends ffc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dfc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // ffc
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (gfc.g) {
                    break;
                } else if (((byte) ((gfc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & nr7.d4)) != 0) {
                }
                break;
            default:
                if (gfc.g) {
                    break;
                } else if (((byte) ((gfc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & nr7.d4)) != 0) {
                }
                break;
        }
        return gfc.e(j, obj);
    }

    @Override // ffc
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // ffc
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // ffc
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!gfc.g) {
                    gfc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    gfc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!gfc.g) {
                    gfc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    gfc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // ffc
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!gfc.g) {
                    gfc.l(j, obj, b);
                    break;
                } else {
                    gfc.k(j, obj, b);
                    break;
                }
            default:
                if (!gfc.g) {
                    gfc.l(j, obj, b);
                    break;
                } else {
                    gfc.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // ffc
    public final void f(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // ffc
    public final void g(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // ffc
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
