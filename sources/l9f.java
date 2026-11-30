// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class l9f extends aec {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l9f(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // aec
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!p9f.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!p9f.g) {
                    break;
                } else {
                    break;
                }
        }
        return p9f.o(j, obj);
    }

    @Override // aec
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!p9f.g) {
                    p9f.j(obj, j, b);
                    break;
                } else {
                    p9f.h(j, obj, b);
                    break;
                }
            default:
                if (!p9f.g) {
                    p9f.j(obj, j, b);
                    break;
                } else {
                    p9f.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // aec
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

    @Override // aec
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

    @Override // aec
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!p9f.g) {
                    p9f.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    p9f.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!p9f.g) {
                    p9f.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    p9f.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // aec
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (p9f.g) {
                    if (p9f.n(j, obj) == 0) {
                    }
                } else if (p9f.o(j, obj) == 0) {
                }
                break;
            default:
                if (p9f.g) {
                    if (p9f.n(j, obj) == 0) {
                    }
                } else if (p9f.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // aec
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // aec
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
