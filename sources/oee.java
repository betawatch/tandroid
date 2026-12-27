// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class oee extends qee {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oee(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // qee
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (ree.g) {
                    break;
                } else if (((byte) ((ree.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & e38.d4)) != 0) {
                }
                break;
            default:
                if (ree.g) {
                    break;
                } else if (((byte) ((ree.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & e38.d4)) != 0) {
                }
                break;
        }
        return ree.e(j, obj);
    }

    @Override // qee
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // qee
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // qee
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!ree.g) {
                    ree.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ree.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!ree.g) {
                    ree.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ree.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // qee
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!ree.g) {
                    ree.l(j, obj, b);
                    break;
                } else {
                    ree.k(j, obj, b);
                    break;
                }
            default:
                if (!ree.g) {
                    ree.l(j, obj, b);
                    break;
                } else {
                    ree.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // qee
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

    @Override // qee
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

    @Override // qee
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
