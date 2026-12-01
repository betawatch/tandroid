// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ipe extends hfc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ipe(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // hfc
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // hfc
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // hfc
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!wpe.g) {
                    wpe.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    wpe.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!wpe.g) {
                    wpe.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    wpe.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // hfc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!wpe.g) {
                    wpe.d(obj, j, b);
                    break;
                } else {
                    wpe.c(obj, j, b);
                    break;
                }
            default:
                if (!wpe.g) {
                    wpe.d(obj, j, b);
                    break;
                } else {
                    wpe.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // hfc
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

    @Override // hfc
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

    @Override // hfc
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!wpe.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!wpe.g) {
                    break;
                } else {
                    break;
                }
        }
        return wpe.k(obj, j);
    }
}
