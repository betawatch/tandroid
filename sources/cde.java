// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cde extends ede {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cde(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // ede
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (fde.g) {
                    break;
                } else if (((byte) ((fde.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & q28.d4)) != 0) {
                }
                break;
            default:
                if (fde.g) {
                    break;
                } else if (((byte) ((fde.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & q28.d4)) != 0) {
                }
                break;
        }
        return fde.e(j, obj);
    }

    @Override // ede
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // ede
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // ede
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!fde.g) {
                    fde.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    fde.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!fde.g) {
                    fde.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    fde.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // ede
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!fde.g) {
                    fde.l(j, obj, b);
                    break;
                } else {
                    fde.k(j, obj, b);
                    break;
                }
            default:
                if (!fde.g) {
                    fde.l(j, obj, b);
                    break;
                } else {
                    fde.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // ede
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

    @Override // ede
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

    @Override // ede
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
