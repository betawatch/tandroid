// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bef extends sic {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bef(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // sic
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!fef.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!fef.g) {
                    break;
                } else {
                    break;
                }
        }
        return fef.o(j, obj);
    }

    @Override // sic
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!fef.g) {
                    fef.j(obj, j, b);
                    break;
                } else {
                    fef.h(j, obj, b);
                    break;
                }
            default:
                if (!fef.g) {
                    fef.j(obj, j, b);
                    break;
                } else {
                    fef.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // sic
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

    @Override // sic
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

    @Override // sic
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!fef.g) {
                    fef.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    fef.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!fef.g) {
                    fef.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    fef.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // sic
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (fef.g) {
                    if (fef.n(j, obj) == 0) {
                    }
                } else if (fef.o(j, obj) == 0) {
                }
                break;
            default:
                if (fef.g) {
                    if (fef.n(j, obj) == 0) {
                    }
                } else if (fef.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // sic
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // sic
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
