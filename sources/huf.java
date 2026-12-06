// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class huf extends yhc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ huf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // yhc
    public final double k(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // yhc
    public final float p(Object obj, long j) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // yhc
    public final void s(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!iuf.g) {
                    iuf.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    iuf.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!iuf.g) {
                    iuf.d(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    iuf.c(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // yhc
    public final void u(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!iuf.g) {
                    iuf.d(obj, j, b);
                    break;
                } else {
                    iuf.c(obj, j, b);
                    break;
                }
            default:
                if (!iuf.g) {
                    iuf.d(obj, j, b);
                    break;
                } else {
                    iuf.c(obj, j, b);
                    break;
                }
        }
    }

    @Override // yhc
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

    @Override // yhc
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

    @Override // yhc
    public final boolean x(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (!iuf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!iuf.g) {
                    break;
                } else {
                    break;
                }
        }
        return iuf.k(obj, j);
    }
}
