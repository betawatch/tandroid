// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cdf extends rhc {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cdf(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // rhc
    public final byte j(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!gdf.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!gdf.g) {
                    break;
                } else {
                    break;
                }
        }
        return gdf.o(j, obj);
    }

    @Override // rhc
    public final void l(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!gdf.g) {
                    gdf.j(obj, j, b);
                    break;
                } else {
                    gdf.h(j, obj, b);
                    break;
                }
            default:
                if (!gdf.g) {
                    gdf.j(obj, j, b);
                    break;
                } else {
                    gdf.h(j, obj, b);
                    break;
                }
        }
    }

    @Override // rhc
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

    @Override // rhc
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

    @Override // rhc
    public final void o(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!gdf.g) {
                    gdf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    gdf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!gdf.g) {
                    gdf.j(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    gdf.h(j, obj, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // rhc
    public final boolean q(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (gdf.g) {
                    if (gdf.n(j, obj) == 0) {
                    }
                } else if (gdf.o(j, obj) == 0) {
                }
                break;
            default:
                if (gdf.g) {
                    if (gdf.n(j, obj) == 0) {
                    }
                } else if (gdf.o(j, obj) == 0) {
                }
                break;
        }
        return true;
    }

    @Override // rhc
    public final float r(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // rhc
    public final double t(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }
}
