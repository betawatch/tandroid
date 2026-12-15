// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ikc extends kkc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ikc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // kkc
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (lkc.g) {
                    break;
                } else if (((byte) ((lkc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & sv7.d4)) != 0) {
                }
                break;
            default:
                if (lkc.g) {
                    break;
                } else if (((byte) ((lkc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & sv7.d4)) != 0) {
                }
                break;
        }
        return lkc.e(j, obj);
    }

    @Override // kkc
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // kkc
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // kkc
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!lkc.g) {
                    lkc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    lkc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!lkc.g) {
                    lkc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    lkc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // kkc
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!lkc.g) {
                    lkc.l(j, obj, b);
                    break;
                } else {
                    lkc.k(j, obj, b);
                    break;
                }
            default:
                if (!lkc.g) {
                    lkc.l(j, obj, b);
                    break;
                } else {
                    lkc.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // kkc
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

    @Override // kkc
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

    @Override // kkc
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
