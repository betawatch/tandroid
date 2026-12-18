// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a5f extends etc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a5f(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // etc
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // etc
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // etc
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!o5f.g) {
                    o5f.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    o5f.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!o5f.g) {
                    o5f.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    o5f.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // etc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!o5f.g) {
                    o5f.d(obj, j, b);
                    break;
                } else {
                    o5f.c(obj, j, b);
                    break;
                }
            default:
                if (!o5f.g) {
                    o5f.d(obj, j, b);
                    break;
                } else {
                    o5f.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // etc
    public final void v(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // etc
    public final void w(Object obj, long j, float f) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
            case 0:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // etc
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!o5f.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!o5f.g) {
                    break;
                } else {
                    break;
                }
        }
        return o5f.k(obj, j);
    }
}
