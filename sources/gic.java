// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gic extends iic {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gic(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // iic
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (jic.g) {
                    break;
                } else if (((byte) ((jic.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & ru7.d4)) != 0) {
                }
                break;
            default:
                if (jic.g) {
                    break;
                } else if (((byte) ((jic.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & ru7.d4)) != 0) {
                }
                break;
        }
        return jic.e(j, obj);
    }

    @Override // iic
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // iic
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // iic
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!jic.g) {
                    jic.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    jic.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!jic.g) {
                    jic.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    jic.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // iic
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!jic.g) {
                    jic.l(j, obj, b);
                    break;
                } else {
                    jic.k(j, obj, b);
                    break;
                }
            default:
                if (!jic.g) {
                    jic.l(j, obj, b);
                    break;
                } else {
                    jic.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // iic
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

    @Override // iic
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

    @Override // iic
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
