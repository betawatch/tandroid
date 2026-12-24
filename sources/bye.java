// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class bye extends enc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bye(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // enc
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // enc
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // enc
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!pye.g) {
                    pye.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    pye.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!pye.g) {
                    pye.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    pye.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // enc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!pye.g) {
                    pye.d(obj, j, b);
                    break;
                } else {
                    pye.c(obj, j, b);
                    break;
                }
            default:
                if (!pye.g) {
                    pye.d(obj, j, b);
                    break;
                } else {
                    pye.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // enc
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

    @Override // enc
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

    @Override // enc
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!pye.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!pye.g) {
                    break;
                } else {
                    break;
                }
        }
        return pye.k(obj, j);
    }
}
