// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class idf extends yhc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ idf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // yhc
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!mdf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!mdf.g) {
                    break;
                } else {
                    break;
                }
        }
        return mdf.o(j, obj);
    }

    @Override // yhc
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!mdf.g) {
                    mdf.j(obj, j, b);
                    break;
                } else {
                    mdf.h(j, obj, b);
                    break;
                }
            default:
                if (!mdf.g) {
                    mdf.j(obj, j, b);
                    break;
                } else {
                    mdf.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // yhc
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

    @Override // yhc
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

    @Override // yhc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!mdf.g) {
                    mdf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    mdf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!mdf.g) {
                    mdf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    mdf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // yhc
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (mdf.g) {
                    if (mdf.n(j, obj) == 0) {
                    }
                } else if (mdf.o(j, obj) == 0) {
                }
                break;
            default:
                if (mdf.g) {
                    if (mdf.n(j, obj) == 0) {
                    }
                } else if (mdf.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // yhc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // yhc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
