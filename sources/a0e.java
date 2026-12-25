// default package

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class a0e implements l68 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final hj4 f = new hj4("key", y50.o(bxb.p(uzd.class, new nyd(1))));
    public static final hj4 g = new hj4("value", y50.o(bxb.p(uzd.class, new nyd(2))));
    public static final ezd h = ezd.d;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final ld9 d = new ld9(this, (byte) 2);

    public a0e(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(hj4 hj4Var) {
        uzd uzdVar = (uzd) hj4Var.b(uzd.class);
        if (uzdVar != null) {
            return uzdVar.zza();
        }
        throw new qa4("Field has no @Protobuf config");
    }

    @Override // l68
    public final l68 a(hj4 hj4Var, Object obj) {
        c(hj4Var, obj, true);
        return this;
    }

    public final void b(hj4 hj4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(hj4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(hj4 hj4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((j(hj4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    c(hj4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    k(h, hj4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(hj4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((j(hj4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                i(hj4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                h(hj4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(hj4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            k68 k68Var = (k68) this.b.get(obj.getClass());
            if (k68Var != null) {
                k(k68Var, hj4Var, obj, z);
                return;
            }
            lxc lxcVar = (lxc) this.c.get(obj.getClass());
            if (lxcVar != null) {
                ld9 ld9Var = this.d;
                ld9Var.b = false;
                ld9Var.d = hj4Var;
                ld9Var.c = z;
                lxcVar.a(obj, ld9Var);
                return;
            }
            if (obj instanceof jzd) {
                h(hj4Var, ((jzd) obj).zza(), true);
            } else if (obj instanceof Enum) {
                h(hj4Var, ((Enum) obj).ordinal(), true);
            } else {
                k(ezd.e, hj4Var, obj, z);
            }
        }
    }

    @Override // l68
    public final /* synthetic */ l68 d(hj4 hj4Var, boolean z) {
        h(hj4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // l68
    public final /* synthetic */ l68 e(hj4 hj4Var, int i) {
        h(hj4Var, i, true);
        return this;
    }

    @Override // l68
    public final l68 f(hj4 hj4Var, double d) {
        b(hj4Var, d, true);
        return this;
    }

    @Override // l68
    public final /* synthetic */ l68 g(hj4 hj4Var, long j) {
        i(hj4Var, j, true);
        return this;
    }

    public final void h(hj4 hj4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        uzd uzdVar = (uzd) hj4Var.b(uzd.class);
        if (uzdVar == null) {
            throw new qa4("Field has no @Protobuf config");
        }
        int ordinal = uzdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(uzdVar.zza() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(uzdVar.zza() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((uzdVar.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void i(hj4 hj4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        uzd uzdVar = (uzd) hj4Var.b(uzd.class);
        if (uzdVar == null) {
            throw new qa4("Field has no @Protobuf config");
        }
        int ordinal = uzdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(uzdVar.zza() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(uzdVar.zza() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((uzdVar.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void k(k68 k68Var, hj4 hj4Var, Object obj, boolean z) {
        tf6 tf6Var = new tf6((byte) 2);
        tf6Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = tf6Var;
            try {
                k68Var.a(obj, this);
                this.a = outputStream;
                long j = tf6Var.b;
                tf6Var.close();
                if (z && j == 0) {
                    return;
                }
                l((j(hj4Var) << 3) | 2);
                m(j);
                k68Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                tf6Var.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }

    public final void l(int i) {
        while (true) {
            long j = i & (-128);
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i & v28.K1);
                return;
            } else {
                outputStream.write((i & v28.K1) | 128);
                i >>>= 7;
            }
        }
    }

    public final void m(long j) {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & v28.K1);
                return;
            } else {
                outputStream.write((((int) j) & v28.K1) | 128);
                j >>>= 7;
            }
        }
    }
}
