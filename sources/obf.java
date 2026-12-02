// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class obf extends cgc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ obf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // cgc
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!sbf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!sbf.g) {
                    break;
                } else {
                    break;
                }
        }
        return sbf.o(j, obj);
    }

    @Override // cgc
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!sbf.g) {
                    sbf.j(obj, j, b);
                    break;
                } else {
                    sbf.h(j, obj, b);
                    break;
                }
            default:
                if (!sbf.g) {
                    sbf.j(obj, j, b);
                    break;
                } else {
                    sbf.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // cgc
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

    @Override // cgc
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

    @Override // cgc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!sbf.g) {
                    sbf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    sbf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!sbf.g) {
                    sbf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    sbf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // cgc
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (sbf.g) {
                    if (sbf.n(j, obj) == 0) {
                    }
                } else if (sbf.o(j, obj) == 0) {
                }
                break;
            default:
                if (sbf.g) {
                    if (sbf.n(j, obj) == 0) {
                    }
                } else if (sbf.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // cgc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // cgc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
