// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ndi extends dhf {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ndi(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // dhf
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!rdi.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!rdi.g) {
                    break;
                } else {
                    break;
                }
        }
        return rdi.o(j, obj);
    }

    @Override // dhf
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!rdi.g) {
                    rdi.j(obj, j, b);
                    break;
                } else {
                    rdi.h(j, obj, b);
                    break;
                }
            default:
                if (!rdi.g) {
                    rdi.j(obj, j, b);
                    break;
                } else {
                    rdi.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // dhf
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

    @Override // dhf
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

    @Override // dhf
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!rdi.g) {
                    rdi.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    rdi.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!rdi.g) {
                    rdi.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    rdi.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // dhf
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (rdi.g) {
                    if (rdi.n(j, obj) == 0) {
                    }
                } else if (rdi.o(j, obj) == 0) {
                }
                break;
            default:
                if (rdi.g) {
                    if (rdi.n(j, obj) == 0) {
                    }
                } else if (rdi.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // dhf
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // dhf
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
