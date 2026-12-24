// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kvc extends mvc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kvc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // mvc
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (nvc.g) {
                    break;
                } else if (((byte) ((nvc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & j38.d4)) != 0) {
                }
                break;
            default:
                if (nvc.g) {
                    break;
                } else if (((byte) ((nvc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & j38.d4)) != 0) {
                }
                break;
        }
        return nvc.e(j, obj);
    }

    @Override // mvc
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // mvc
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // mvc
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!nvc.g) {
                    nvc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    nvc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!nvc.g) {
                    nvc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    nvc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // mvc
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!nvc.g) {
                    nvc.l(j, obj, b);
                    break;
                } else {
                    nvc.k(j, obj, b);
                    break;
                }
            default:
                if (!nvc.g) {
                    nvc.l(j, obj, b);
                    break;
                } else {
                    nvc.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // mvc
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

    @Override // mvc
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

    @Override // mvc
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
