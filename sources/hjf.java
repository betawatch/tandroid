// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class hjf extends enc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hjf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // enc
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!ljf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!ljf.g) {
                    break;
                } else {
                    break;
                }
        }
        return ljf.o(j, obj);
    }

    @Override // enc
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!ljf.g) {
                    ljf.j(obj, j, b);
                    break;
                } else {
                    ljf.h(j, obj, b);
                    break;
                }
            default:
                if (!ljf.g) {
                    ljf.j(obj, j, b);
                    break;
                } else {
                    ljf.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // enc
    public final void m(Object obj, long j, double d) {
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
    public final void n(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // enc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!ljf.g) {
                    ljf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ljf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!ljf.g) {
                    ljf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ljf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // enc
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (ljf.g) {
                    if (ljf.n(j, obj) == 0) {
                    }
                } else if (ljf.o(j, obj) == 0) {
                }
                break;
            default:
                if (ljf.g) {
                    if (ljf.n(j, obj) == 0) {
                    }
                } else if (ljf.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // enc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // enc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
