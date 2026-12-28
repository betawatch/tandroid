// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class g5f extends i5f {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g5f(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // i5f
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (j5f.g) {
                    break;
                } else if (((byte) ((j5f.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & yv7.d4)) != 0) {
                }
                break;
            default:
                if (j5f.g) {
                    break;
                } else if (((byte) ((j5f.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & yv7.d4)) != 0) {
                }
                break;
        }
        return j5f.e(j, obj);
    }

    @Override // i5f
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // i5f
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // i5f
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!j5f.g) {
                    j5f.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    j5f.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!j5f.g) {
                    j5f.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    j5f.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // i5f
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!j5f.g) {
                    j5f.l(j, obj, b);
                    break;
                } else {
                    j5f.k(j, obj, b);
                    break;
                }
            default:
                if (!j5f.g) {
                    j5f.l(j, obj, b);
                    break;
                } else {
                    j5f.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // i5f
    public final void f(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // i5f
    public final void g(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // i5f
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
