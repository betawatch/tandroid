// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jah extends ede {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jah(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // ede
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!nah.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!nah.g) {
                    break;
                } else {
                    break;
                }
        }
        return nah.o(j, obj);
    }

    @Override // ede
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!nah.g) {
                    nah.j(obj, j, b);
                    break;
                } else {
                    nah.h(j, obj, b);
                    break;
                }
            default:
                if (!nah.g) {
                    nah.j(obj, j, b);
                    break;
                } else {
                    nah.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // ede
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

    @Override // ede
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

    @Override // ede
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!nah.g) {
                    nah.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    nah.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!nah.g) {
                    nah.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    nah.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // ede
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (nah.g) {
                    if (nah.n(j, obj) == 0) {
                    }
                } else if (nah.o(j, obj) == 0) {
                }
                break;
            default:
                if (nah.g) {
                    if (nah.n(j, obj) == 0) {
                    }
                } else if (nah.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // ede
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // ede
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
