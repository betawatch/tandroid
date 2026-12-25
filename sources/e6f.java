// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e6f extends duc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e6f(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // duc
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // duc
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // duc
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!s6f.g) {
                    s6f.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    s6f.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!s6f.g) {
                    s6f.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    s6f.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // duc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!s6f.g) {
                    s6f.d(obj, j, b);
                    break;
                } else {
                    s6f.c(obj, j, b);
                    break;
                }
            default:
                if (!s6f.g) {
                    s6f.d(obj, j, b);
                    break;
                } else {
                    s6f.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // duc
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

    @Override // duc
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

    @Override // duc
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!s6f.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!s6f.g) {
                    break;
                } else {
                    break;
                }
        }
        return s6f.k(obj, j);
    }
}
