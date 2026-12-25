// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jrf extends duc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jrf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // duc
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!nrf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!nrf.g) {
                    break;
                } else {
                    break;
                }
        }
        return nrf.o(j, obj);
    }

    @Override // duc
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!nrf.g) {
                    nrf.j(obj, j, b);
                    break;
                } else {
                    nrf.h(j, obj, b);
                    break;
                }
            default:
                if (!nrf.g) {
                    nrf.j(obj, j, b);
                    break;
                } else {
                    nrf.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // duc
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

    @Override // duc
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

    @Override // duc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!nrf.g) {
                    nrf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    nrf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!nrf.g) {
                    nrf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    nrf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // duc
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (nrf.g) {
                    if (nrf.n(j, obj) == 0) {
                    }
                } else if (nrf.o(j, obj) == 0) {
                }
                break;
            default:
                if (nrf.g) {
                    if (nrf.n(j, obj) == 0) {
                    }
                } else if (nrf.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // duc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // duc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
