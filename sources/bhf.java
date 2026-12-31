// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bhf extends dhf {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bhf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // dhf
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (ehf.g) {
                    break;
                } else if (((byte) ((ehf.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & ws7.d4)) != 0) {
                }
                break;
            default:
                if (ehf.g) {
                    break;
                } else if (((byte) ((ehf.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & ws7.d4)) != 0) {
                }
                break;
        }
        return ehf.e(j, obj);
    }

    @Override // dhf
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // dhf
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // dhf
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!ehf.g) {
                    ehf.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ehf.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!ehf.g) {
                    ehf.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ehf.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // dhf
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!ehf.g) {
                    ehf.l(j, obj, b);
                    break;
                } else {
                    ehf.k(j, obj, b);
                    break;
                }
            default:
                if (!ehf.g) {
                    ehf.l(j, obj, b);
                    break;
                } else {
                    ehf.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // dhf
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

    @Override // dhf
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

    @Override // dhf
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
