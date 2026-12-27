// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tqg extends qee {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tqg(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // qee
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // qee
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // qee
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!hrg.g) {
                    hrg.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    hrg.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!hrg.g) {
                    hrg.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    hrg.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // qee
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!hrg.g) {
                    hrg.d(obj, j, b);
                    break;
                } else {
                    hrg.c(obj, j, b);
                    break;
                }
            default:
                if (!hrg.g) {
                    hrg.d(obj, j, b);
                    break;
                } else {
                    hrg.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // qee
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

    @Override // qee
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

    @Override // qee
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!hrg.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!hrg.g) {
                    break;
                } else {
                    break;
                }
        }
        return hrg.k(obj, j);
    }
}
