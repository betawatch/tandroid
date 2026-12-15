// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lff extends bkc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lff(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // bkc
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!pff.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!pff.g) {
                    break;
                } else {
                    break;
                }
        }
        return pff.o(j, obj);
    }

    @Override // bkc
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!pff.g) {
                    pff.j(obj, j, b);
                    break;
                } else {
                    pff.h(j, obj, b);
                    break;
                }
            default:
                if (!pff.g) {
                    pff.j(obj, j, b);
                    break;
                } else {
                    pff.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // bkc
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

    @Override // bkc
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

    @Override // bkc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!pff.g) {
                    pff.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    pff.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!pff.g) {
                    pff.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    pff.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // bkc
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (pff.g) {
                    if (pff.n(j, obj) == 0) {
                    }
                } else if (pff.o(j, obj) == 0) {
                }
                break;
            default:
                if (pff.g) {
                    if (pff.n(j, obj) == 0) {
                    }
                } else if (pff.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // bkc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // bkc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
