// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class n7f extends mvc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n7f(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // mvc
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // mvc
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // mvc
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!b8f.g) {
                    b8f.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    b8f.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!b8f.g) {
                    b8f.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    b8f.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // mvc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!b8f.g) {
                    b8f.d(obj, j, b);
                    break;
                } else {
                    b8f.c(obj, j, b);
                    break;
                }
            default:
                if (!b8f.g) {
                    b8f.d(obj, j, b);
                    break;
                } else {
                    b8f.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // mvc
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

    @Override // mvc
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

    @Override // mvc
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!b8f.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!b8f.g) {
                    break;
                } else {
                    break;
                }
        }
        return b8f.k(obj, j);
    }
}
