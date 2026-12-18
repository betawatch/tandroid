// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fqf extends etc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fqf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // etc
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!jqf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!jqf.g) {
                    break;
                } else {
                    break;
                }
        }
        return jqf.o(j, obj);
    }

    @Override // etc
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!jqf.g) {
                    jqf.j(obj, j, b);
                    break;
                } else {
                    jqf.h(j, obj, b);
                    break;
                }
            default:
                if (!jqf.g) {
                    jqf.j(obj, j, b);
                    break;
                } else {
                    jqf.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // etc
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

    @Override // etc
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

    @Override // etc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!jqf.g) {
                    jqf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    jqf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!jqf.g) {
                    jqf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    jqf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // etc
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (jqf.g) {
                    if (jqf.n(j, obj) == 0) {
                    }
                } else if (jqf.o(j, obj) == 0) {
                }
                break;
            default:
                if (jqf.g) {
                    if (jqf.n(j, obj) == 0) {
                    }
                } else if (jqf.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // etc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // etc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
