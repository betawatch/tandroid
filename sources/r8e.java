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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class r8e implements k58 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final fi4 f = new fi4("key", y40.o(cyb.n(i8e.class, new d6e(1))));
    public static final fi4 g = new fi4("value", y40.o(cyb.n(i8e.class, new d6e(2))));
    public static final zxd h = zxd.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final sc9 d = new sc9(this, (byte) 3);

    public r8e(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(fi4 fi4Var) {
        i8e i8eVar = (i8e) fi4Var.b(i8e.class);
        if (i8eVar != null) {
            return i8eVar.zza();
        }
        throw new l94("Field has no @Protobuf config");
    }

    @Override // k58
    public final k58 a(fi4 fi4Var, Object obj) {
        c(fi4Var, obj, true);
        return this;
    }

    public final void b(fi4 fi4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(fi4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(fi4 fi4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((j(fi4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    c(fi4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    k(h, fi4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(fi4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((j(fi4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                i(fi4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                h(fi4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(fi4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            j58 j58Var = (j58) this.b.get(obj.getClass());
            if (j58Var != null) {
                k(j58Var, fi4Var, obj, z);
                return;
            }
            hwc hwcVar = (hwc) this.c.get(obj.getClass());
            if (hwcVar != null) {
                sc9 sc9Var = this.d;
                sc9Var.b = false;
                sc9Var.d = fi4Var;
                sc9Var.c = z;
                hwcVar.a(obj, sc9Var);
                return;
            }
            if (obj instanceof v7e) {
                h(fi4Var, ((v7e) obj).zza(), true);
            } else if (obj instanceof Enum) {
                h(fi4Var, ((Enum) obj).ordinal(), true);
            } else {
                k(zxd.g, fi4Var, obj, z);
            }
        }
    }

    @Override // k58
    public final /* synthetic */ k58 d(fi4 fi4Var, boolean z) {
        h(fi4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // k58
    public final /* synthetic */ k58 e(fi4 fi4Var, int i) {
        h(fi4Var, i, true);
        return this;
    }

    @Override // k58
    public final k58 f(fi4 fi4Var, double d) {
        b(fi4Var, d, true);
        return this;
    }

    @Override // k58
    public final /* synthetic */ k58 g(fi4 fi4Var, long j) {
        i(fi4Var, j, true);
        return this;
    }

    public final void h(fi4 fi4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        i8e i8eVar = (i8e) fi4Var.b(i8e.class);
        if (i8eVar == null) {
            throw new l94("Field has no @Protobuf config");
        }
        int ordinal = i8eVar.zzb().ordinal();
        if (ordinal == 0) {
            l(i8eVar.zza() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(i8eVar.zza() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((i8eVar.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void i(fi4 fi4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        i8e i8eVar = (i8e) fi4Var.b(i8e.class);
        if (i8eVar == null) {
            throw new l94("Field has no @Protobuf config");
        }
        int ordinal = i8eVar.zzb().ordinal();
        if (ordinal == 0) {
            l(i8eVar.zza() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(i8eVar.zza() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((i8eVar.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void k(j58 j58Var, fi4 fi4Var, Object obj, boolean z) {
        ne6 ne6Var = new ne6((byte) 3);
        ne6Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = ne6Var;
            try {
                j58Var.a(obj, this);
                this.a = outputStream;
                long j = ne6Var.b;
                ne6Var.close();
                if (z && j == 0) {
                    return;
                }
                l((j(fi4Var) << 3) | 2);
                m(j);
                j58Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                ne6Var.close();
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
            int i2 = i & v18.K1;
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i2);
                return;
            } else {
                outputStream.write(i2 | 128);
                i >>>= 7;
            }
        }
    }

    public final void m(long j) {
        while (true) {
            long j2 = (-128) & j;
            int i = ((int) j) & v18.K1;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(i);
                return;
            } else {
                outputStream.write(i | 128);
                j >>>= 7;
            }
        }
    }
}
