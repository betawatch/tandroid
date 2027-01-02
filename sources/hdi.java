// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hdi extends chf {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hdi(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // chf
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!ldi.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!ldi.g) {
                    break;
                } else {
                    break;
                }
        }
        return ldi.o(j, obj);
    }

    @Override // chf
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!ldi.g) {
                    ldi.j(obj, j, b);
                    break;
                } else {
                    ldi.h(j, obj, b);
                    break;
                }
            default:
                if (!ldi.g) {
                    ldi.j(obj, j, b);
                    break;
                } else {
                    ldi.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // chf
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

    @Override // chf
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

    @Override // chf
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!ldi.g) {
                    ldi.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ldi.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!ldi.g) {
                    ldi.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ldi.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // chf
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (ldi.g) {
                    if (ldi.n(j, obj) == 0) {
                    }
                } else if (ldi.o(j, obj) == 0) {
                }
                break;
            default:
                if (ldi.g) {
                    if (ldi.n(j, obj) == 0) {
                    }
                } else if (ldi.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // chf
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // chf
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
