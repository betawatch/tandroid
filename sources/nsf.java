// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class nsf extends cgc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nsf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // cgc
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // cgc
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // cgc
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!osf.g) {
                    osf.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    osf.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!osf.g) {
                    osf.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    osf.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // cgc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!osf.g) {
                    osf.d(obj, j, b);
                    break;
                } else {
                    osf.c(obj, j, b);
                    break;
                }
            default:
                if (!osf.g) {
                    osf.d(obj, j, b);
                    break;
                } else {
                    osf.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // cgc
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

    @Override // cgc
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

    @Override // cgc
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!osf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!osf.g) {
                    break;
                } else {
                    break;
                }
        }
        return osf.k(obj, j);
    }
}
