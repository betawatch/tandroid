// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cdc extends edc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cdc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // edc
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (fdc.g) {
                    break;
                } else if (((byte) ((fdc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & op7.d4)) != 0) {
                }
                break;
            default:
                if (fdc.g) {
                    break;
                } else if (((byte) ((fdc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & op7.d4)) != 0) {
                }
                break;
        }
        return fdc.e(j, obj);
    }

    @Override // edc
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // edc
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // edc
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!fdc.g) {
                    fdc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    fdc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!fdc.g) {
                    fdc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    fdc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // edc
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!fdc.g) {
                    fdc.l(j, obj, b);
                    break;
                } else {
                    fdc.k(j, obj, b);
                    break;
                }
            default:
                if (!fdc.g) {
                    fdc.l(j, obj, b);
                    break;
                } else {
                    fdc.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // edc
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

    @Override // edc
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

    @Override // edc
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
