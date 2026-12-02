// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class hqe extends cgc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hqe(Unsafe unsafe, byte b) {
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
                if (!vqe.g) {
                    vqe.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    vqe.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!vqe.g) {
                    vqe.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    vqe.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // cgc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!vqe.g) {
                    vqe.d(obj, j, b);
                    break;
                } else {
                    vqe.c(obj, j, b);
                    break;
                }
            default:
                if (!vqe.g) {
                    vqe.d(obj, j, b);
                    break;
                } else {
                    vqe.c(obj, j, b);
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
                if (!vqe.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!vqe.g) {
                    break;
                } else {
                    break;
                }
        }
        return vqe.k(obj, j);
    }
}
