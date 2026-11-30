// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rcc extends tcc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rcc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // tcc
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (ucc.g) {
                    break;
                } else if (((byte) ((ucc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & ep7.d4)) != 0) {
                }
                break;
            default:
                if (ucc.g) {
                    break;
                } else if (((byte) ((ucc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & ep7.d4)) != 0) {
                }
                break;
        }
        return ucc.e(j, obj);
    }

    @Override // tcc
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // tcc
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // tcc
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!ucc.g) {
                    ucc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ucc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!ucc.g) {
                    ucc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ucc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // tcc
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!ucc.g) {
                    ucc.l(j, obj, b);
                    break;
                } else {
                    ucc.k(j, obj, b);
                    break;
                }
            default:
                if (!ucc.g) {
                    ucc.l(j, obj, b);
                    break;
                } else {
                    ucc.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // tcc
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

    @Override // tcc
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

    @Override // tcc
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
