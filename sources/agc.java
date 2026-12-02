// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class agc extends cgc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ agc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // cgc
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (dgc.g) {
                    break;
                } else if (((byte) ((dgc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & es7.d4)) != 0) {
                }
                break;
            default:
                if (dgc.g) {
                    break;
                } else if (((byte) ((dgc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & es7.d4)) != 0) {
                }
                break;
        }
        return dgc.e(j, obj);
    }

    @Override // cgc
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // cgc
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // cgc
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!dgc.g) {
                    dgc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    dgc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!dgc.g) {
                    dgc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    dgc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // cgc
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!dgc.g) {
                    dgc.l(j, obj, b);
                    break;
                } else {
                    dgc.k(j, obj, b);
                    break;
                }
            default:
                if (!dgc.g) {
                    dgc.l(j, obj, b);
                    break;
                } else {
                    dgc.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // cgc
    public final void f(Object obj, long j, double d) {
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
    public final void g(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // cgc
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
