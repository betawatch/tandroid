// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bsh extends chf {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bsh(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // chf
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // chf
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // chf
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!psh.g) {
                    psh.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    psh.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!psh.g) {
                    psh.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    psh.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // chf
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!psh.g) {
                    psh.d(obj, j, b);
                    break;
                } else {
                    psh.c(obj, j, b);
                    break;
                }
            default:
                if (!psh.g) {
                    psh.d(obj, j, b);
                    break;
                } else {
                    psh.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // chf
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

    @Override // chf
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

    @Override // chf
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!psh.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!psh.g) {
                    break;
                } else {
                    break;
                }
        }
        return psh.k(obj, j);
    }
}
