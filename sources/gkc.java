// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gkc extends ikc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gkc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // ikc
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (jkc.g) {
                    break;
                } else if (((byte) ((jkc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & rv7.d4)) != 0) {
                }
                break;
            default:
                if (jkc.g) {
                    break;
                } else if (((byte) ((jkc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & rv7.d4)) != 0) {
                }
                break;
        }
        return jkc.e(j, obj);
    }

    @Override // ikc
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // ikc
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // ikc
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!jkc.g) {
                    jkc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    jkc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!jkc.g) {
                    jkc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    jkc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // ikc
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!jkc.g) {
                    jkc.l(j, obj, b);
                    break;
                } else {
                    jkc.k(j, obj, b);
                    break;
                }
            default:
                if (!jkc.g) {
                    jkc.l(j, obj, b);
                    break;
                } else {
                    jkc.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // ikc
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

    @Override // ikc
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

    @Override // ikc
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
