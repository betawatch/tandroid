// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ffc extends hfc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ffc(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // hfc
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (ifc.g) {
                    break;
                } else if (((byte) ((ifc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & or7.d4)) != 0) {
                }
                break;
            default:
                if (ifc.g) {
                    break;
                } else if (((byte) ((ifc.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & or7.d4)) != 0) {
                }
                break;
        }
        return ifc.e(j, obj);
    }

    @Override // hfc
    public final double b(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // hfc
    public final float c(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // hfc
    public final void d(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!ifc.g) {
                    ifc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ifc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!ifc.g) {
                    ifc.l(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    ifc.k(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // hfc
    public final void e(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!ifc.g) {
                    ifc.l(j, obj, b);
                    break;
                } else {
                    ifc.k(j, obj, b);
                    break;
                }
            default:
                if (!ifc.g) {
                    ifc.l(j, obj, b);
                    break;
                } else {
                    ifc.k(j, obj, b);
                    break;
                }
        }
    }

    @Override // hfc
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

    @Override // hfc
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

    @Override // hfc
    public final boolean i() {
        byte b = this.b;
        return false;
    }
}
