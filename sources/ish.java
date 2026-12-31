// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ish extends dhf {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ish(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // dhf
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // dhf
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // dhf
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!wsh.g) {
                    wsh.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    wsh.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!wsh.g) {
                    wsh.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    wsh.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // dhf
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!wsh.g) {
                    wsh.d(obj, j, b);
                    break;
                } else {
                    wsh.c(obj, j, b);
                    break;
                }
            default:
                if (!wsh.g) {
                    wsh.d(obj, j, b);
                    break;
                } else {
                    wsh.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // dhf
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

    @Override // dhf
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

    @Override // dhf
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!wsh.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!wsh.g) {
                    break;
                } else {
                    break;
                }
        }
        return wsh.k(obj, j);
    }
}
