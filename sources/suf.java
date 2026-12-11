// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class suf extends iic {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ suf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // iic
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // iic
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // iic
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!tuf.g) {
                    tuf.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    tuf.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!tuf.g) {
                    tuf.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    tuf.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // iic
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!tuf.g) {
                    tuf.d(obj, j, b);
                    break;
                } else {
                    tuf.c(obj, j, b);
                    break;
                }
            default:
                if (!tuf.g) {
                    tuf.d(obj, j, b);
                    break;
                } else {
                    tuf.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // iic
    public final void v(Object obj, long j, double d) {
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
    public final void w(Object obj, long j, float f) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
            case 0:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // iic
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!tuf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!tuf.g) {
                    break;
                } else {
                    break;
                }
        }
        return tuf.k(obj, j);
    }
}
