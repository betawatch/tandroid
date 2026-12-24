// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class cnc extends enc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cnc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // enc
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (fnc.g) {
                    break;
                } else if (((byte) ((fnc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & xw7.d4)) != 0) {
                }
                break;
            default:
                if (fnc.g) {
                    break;
                } else if (((byte) ((fnc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & xw7.d4)) != 0) {
                }
                break;
        }
        return fnc.e(j, obj);
    }

    @Override // enc
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // enc
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // enc
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!fnc.g) {
                    fnc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    fnc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!fnc.g) {
                    fnc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    fnc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // enc
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!fnc.g) {
                    fnc.l(j, obj, b);
                    break;
                } else {
                    fnc.k(j, obj, b);
                    break;
                }
            default:
                if (!fnc.g) {
                    fnc.l(j, obj, b);
                    break;
                } else {
                    fnc.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // enc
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

    @Override // enc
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

    @Override // enc
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
