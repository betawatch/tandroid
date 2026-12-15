// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kkc extends mkc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kkc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // mkc
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (nkc.g) {
                    break;
                } else if (((byte) ((nkc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & uv7.d4)) != 0) {
                }
                break;
            default:
                if (nkc.g) {
                    break;
                } else if (((byte) ((nkc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & uv7.d4)) != 0) {
                }
                break;
        }
        return nkc.e(j, obj);
    }

    @Override // mkc
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // mkc
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // mkc
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!nkc.g) {
                    nkc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    nkc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!nkc.g) {
                    nkc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    nkc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // mkc
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!nkc.g) {
                    nkc.l(j, obj, b);
                    break;
                } else {
                    nkc.k(j, obj, b);
                    break;
                }
            default:
                if (!nkc.g) {
                    nkc.l(j, obj, b);
                    break;
                } else {
                    nkc.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // mkc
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

    @Override // mkc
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

    @Override // mkc
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
