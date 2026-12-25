// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class buc extends duc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ buc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // duc
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (euc.g) {
                    break;
                } else if (((byte) ((euc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & v28.d4)) != 0) {
                }
                break;
            default:
                if (euc.g) {
                    break;
                } else if (((byte) ((euc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & v28.d4)) != 0) {
                }
                break;
        }
        return euc.e(j, obj);
    }

    @Override // duc
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // duc
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // duc
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!euc.g) {
                    euc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    euc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!euc.g) {
                    euc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    euc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // duc
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!euc.g) {
                    euc.l(j, obj, b);
                    break;
                } else {
                    euc.k(j, obj, b);
                    break;
                }
            default:
                if (!euc.g) {
                    euc.l(j, obj, b);
                    break;
                } else {
                    euc.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // duc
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

    @Override // duc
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

    @Override // duc
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
