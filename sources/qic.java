// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qic extends sic {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qic(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // sic
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (tic.g) {
                    break;
                } else if (((byte) ((tic.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & dv7.d4)) != 0) {
                }
                break;
            default:
                if (tic.g) {
                    break;
                } else if (((byte) ((tic.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & dv7.d4)) != 0) {
                }
                break;
        }
        return tic.e(j, obj);
    }

    @Override // sic
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // sic
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // sic
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!tic.g) {
                    tic.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    tic.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!tic.g) {
                    tic.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    tic.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // sic
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!tic.g) {
                    tic.l(j, obj, b);
                    break;
                } else {
                    tic.k(j, obj, b);
                    break;
                }
            default:
                if (!tic.g) {
                    tic.l(j, obj, b);
                    break;
                } else {
                    tic.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // sic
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

    @Override // sic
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

    @Override // sic
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
