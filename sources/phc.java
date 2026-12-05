// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class phc extends rhc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ phc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // rhc
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (shc.g) {
                    break;
                } else if (((byte) ((shc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & rt7.d4)) != 0) {
                }
                break;
            default:
                if (shc.g) {
                    break;
                } else if (((byte) ((shc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & rt7.d4)) != 0) {
                }
                break;
        }
        return shc.e(j, obj);
    }

    @Override // rhc
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // rhc
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // rhc
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!shc.g) {
                    shc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    shc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!shc.g) {
                    shc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    shc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // rhc
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!shc.g) {
                    shc.l(j, obj, b);
                    break;
                } else {
                    shc.k(j, obj, b);
                    break;
                }
            default:
                if (!shc.g) {
                    shc.l(j, obj, b);
                    break;
                } else {
                    shc.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // rhc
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

    @Override // rhc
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

    @Override // rhc
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
