// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nme extends tcc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nme(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // tcc
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // tcc
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // tcc
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!bne.g) {
                    bne.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    bne.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!bne.g) {
                    bne.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    bne.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // tcc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!bne.g) {
                    bne.d(obj, j, b);
                    break;
                } else {
                    bne.c(obj, j, b);
                    break;
                }
            default:
                if (!bne.g) {
                    bne.d(obj, j, b);
                    break;
                } else {
                    bne.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // tcc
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

    @Override // tcc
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

    @Override // tcc
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!bne.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!bne.g) {
                    break;
                } else {
                    break;
                }
        }
        return bne.k(obj, j);
    }
}
