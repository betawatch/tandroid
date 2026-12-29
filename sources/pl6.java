// default package

import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pl6 {
    public static final mv2 e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;

    static {
        Unsafe unsafe = ny.a;
        f = unsafe.objectFieldOffset(pl6.class.getDeclaredField("_next$volatile"));
        g = unsafe.objectFieldOffset(pl6.class.getDeclaredField("_state$volatile"));
        e = new mv2("REMOVE_FROZEN", (byte) 3);
    }

    public pl6(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            rfe.b("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        rfe.b("Check failed.");
        throw null;
    }

    public final int a(Runnable runnable) {
        pl6 pl6Var = this;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(pl6Var, j);
            if ((3458764513820540928L & longVolatile) != 0) {
                return (longVolatile & 2305843009213693952L) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            int i3 = pl6Var.c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = pl6Var.b;
            AtomicReferenceArray atomicReferenceArray = pl6Var.d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                if (unsafe.compareAndSwapLong(pl6Var, g, longVolatile, ((-1152921503533105153L) & longVolatile) | (((i2 + 1) & 1073741823) << 30))) {
                    atomicReferenceArray.set(i3 & i2, runnable);
                    pl6 pl6Var2 = this;
                    while ((ny.a.getLongVolatile(pl6Var2, j) & 1152921504606846976L) != 0) {
                        pl6Var2 = pl6Var2.c();
                        AtomicReferenceArray atomicReferenceArray2 = pl6Var2.d;
                        int i4 = pl6Var2.c & i2;
                        Object obj = atomicReferenceArray2.get(i4);
                        if ((obj instanceof ol6) && ((ol6) obj).a == i2) {
                            atomicReferenceArray2.set(i4, runnable);
                        } else {
                            pl6Var2 = null;
                        }
                        if (pl6Var2 == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                pl6Var = this;
            } else {
                int i5 = pl6Var.a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        while (true) {
            long longVolatile = ny.a.getLongVolatile(this, g);
            if ((longVolatile & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & longVolatile) != 0) {
                return false;
            }
            pl6 pl6Var = this;
            if (ny.a.compareAndSwapLong(pl6Var, g, longVolatile, longVolatile | 2305843009213693952L)) {
                return true;
            }
            this = pl6Var;
        }
    }

    public final pl6 c() {
        long j;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = ny.a;
            long j2 = g;
            long longVolatile = unsafe2.getLongVolatile(this, j2);
            if ((longVolatile & 1152921504606846976L) != 0) {
                j = longVolatile;
                break;
            }
            j = 1152921504606846976L | longVolatile;
            if (unsafe2.compareAndSwapLong(this, j2, longVolatile, j)) {
                break;
            }
        }
        while (true) {
            Unsafe unsafe3 = ny.a;
            long j3 = f;
            pl6 pl6Var = (pl6) unsafe3.getObjectVolatile(this, j3);
            if (pl6Var != null) {
                return pl6Var;
            }
            pl6 pl6Var2 = new pl6(this.a << 1, this.b);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = this.c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object obj = this.d.get(i4);
                if (obj == null) {
                    obj = new ol6(i);
                }
                pl6Var2.d.set(pl6Var2.c & i, obj);
                i++;
            }
            ny.a.putLongVolatile(pl6Var2, g, j & (-1152921504606846977L));
            do {
                unsafe = ny.a;
                if (!unsafe.compareAndSwapObject(this, f, (Object) null, pl6Var2)) {
                }
            } while (unsafe.getObjectVolatile(this, j3) == null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0043, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d() {
        pl6 pl6Var = this;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(pl6Var, j);
            if ((longVolatile & 1152921504606846976L) == 0) {
                int i = (int) (longVolatile & 1073741823);
                int i2 = pl6Var.c;
                int i3 = ((int) ((1152921503533105152L & longVolatile) >> 30)) & i2;
                int i4 = i2 & i;
                if (i3 == i4) {
                    break;
                }
                AtomicReferenceArray atomicReferenceArray = pl6Var.d;
                Object obj = atomicReferenceArray.get(i4);
                boolean z = pl6Var.b;
                if (obj == null) {
                    if (z) {
                        break;
                    }
                } else {
                    if (obj instanceof ol6) {
                        break;
                    }
                    long j2 = (i + 1) & 1073741823;
                    if (unsafe.compareAndSwapLong(pl6Var, j, longVolatile, (longVolatile & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i4, null);
                        return obj;
                    }
                    pl6Var = this;
                    if (z) {
                        while (true) {
                            Unsafe unsafe2 = ny.a;
                            long j3 = g;
                            long longVolatile2 = unsafe2.getLongVolatile(pl6Var, j3);
                            int i5 = (int) (longVolatile2 & 1073741823);
                            if ((longVolatile2 & 1152921504606846976L) != 0) {
                                pl6Var = pl6Var.c();
                            } else {
                                if (unsafe2.compareAndSwapLong(pl6Var, j3, longVolatile2, (longVolatile2 & (-1073741824)) | j2)) {
                                    pl6Var.d.set(i5 & pl6Var.c, null);
                                    pl6Var = null;
                                } else {
                                    continue;
                                }
                            }
                            if (pl6Var == null) {
                                return obj;
                            }
                        }
                    }
                }
            } else {
                return e;
            }
        }
    }
}
