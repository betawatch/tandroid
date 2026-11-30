// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class foe extends aec {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ foe(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // aec
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // aec
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // aec
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!toe.g) {
                    toe.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    toe.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!toe.g) {
                    toe.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    toe.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // aec
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!toe.g) {
                    toe.d(obj, j, b);
                    break;
                } else {
                    toe.c(obj, j, b);
                    break;
                }
            default:
                if (!toe.g) {
                    toe.d(obj, j, b);
                    break;
                } else {
                    toe.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // aec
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

    @Override // aec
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

    @Override // aec
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!toe.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!toe.g) {
                    break;
                } else {
                    break;
                }
        }
        return toe.k(obj, j);
    }
}
