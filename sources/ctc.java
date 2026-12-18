// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ctc extends etc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ctc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // etc
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (ftc.g) {
                    break;
                } else if (((byte) ((ftc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & v18.d4)) != 0) {
                }
                break;
            default:
                if (ftc.g) {
                    break;
                } else if (((byte) ((ftc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & v18.d4)) != 0) {
                }
                break;
        }
        return ftc.e(j, obj);
    }

    @Override // etc
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // etc
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // etc
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!ftc.g) {
                    ftc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ftc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!ftc.g) {
                    ftc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ftc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // etc
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!ftc.g) {
                    ftc.l(j, obj, b);
                    break;
                } else {
                    ftc.k(j, obj, b);
                    break;
                }
            default:
                if (!ftc.g) {
                    ftc.l(j, obj, b);
                    break;
                } else {
                    ftc.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // etc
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

    @Override // etc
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

    @Override // etc
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
