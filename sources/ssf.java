// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ssf extends mvc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ssf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // mvc
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!wsf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!wsf.g) {
                    break;
                } else {
                    break;
                }
        }
        return wsf.o(j, obj);
    }

    @Override // mvc
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!wsf.g) {
                    wsf.j(obj, j, b);
                    break;
                } else {
                    wsf.h(j, obj, b);
                    break;
                }
            default:
                if (!wsf.g) {
                    wsf.j(obj, j, b);
                    break;
                } else {
                    wsf.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // mvc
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

    @Override // mvc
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

    @Override // mvc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!wsf.g) {
                    wsf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    wsf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!wsf.g) {
                    wsf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    wsf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // mvc
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (wsf.g) {
                    if (wsf.n(j, obj) == 0) {
                    }
                } else if (wsf.o(j, obj) == 0) {
                }
                break;
            default:
                if (wsf.g) {
                    if (wsf.n(j, obj) == 0) {
                    }
                } else if (wsf.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // mvc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // mvc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
