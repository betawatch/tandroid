// default package

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class q5h extends z8f {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q5h(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // z8f
    public final double A(Object obj, long j) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // z8f
    public final byte B(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!s5h.h) {
                    break;
                } else {
                    break;
                }
            default:
                if (!s5h.h) {
                    break;
                } else {
                    break;
                }
        }
        return s5h.n(j, obj);
    }

    @Override // z8f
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

    @Override // z8f
    public final void n(Object obj, long j, float f) {
        byte b = this.b;
        int floatToIntBits = Float.floatToIntBits(f);
        switch (b) {
            case 0:
                this.a.putInt(obj, j, floatToIntBits);
                break;
            default:
                this.a.putInt(obj, j, floatToIntBits);
                break;
        }
    }

    @Override // z8f
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!s5h.h) {
                    s5h.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    s5h.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!s5h.h) {
                    s5h.e(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    s5h.b(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // z8f
    public final boolean y(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (s5h.h) {
                    if (s5h.m(j, obj) == 0) {
                    }
                } else if (s5h.n(j, obj) == 0) {
                }
                break;
            default:
                if (s5h.h) {
                    if (s5h.m(j, obj) == 0) {
                    }
                } else if (s5h.n(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // z8f
    public final float z(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }
}
