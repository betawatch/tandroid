// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fji extends i5f {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fji(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // i5f
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // i5f
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // i5f
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!gji.g) {
                    gji.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    gji.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!gji.g) {
                    gji.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    gji.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // i5f
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!gji.g) {
                    gji.d(obj, j, b);
                    break;
                } else {
                    gji.c(obj, j, b);
                    break;
                }
            default:
                if (!gji.g) {
                    gji.d(obj, j, b);
                    break;
                } else {
                    gji.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // i5f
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

    @Override // i5f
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

    @Override // i5f
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!gji.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!gji.g) {
                    break;
                } else {
                    break;
                }
        }
        return gji.k(obj, j);
    }
}
