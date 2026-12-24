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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class v1e implements n08 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final pe4 f = new pe4("key", o40.o(m0c.p(m1e.class, new gzd(1))));
    public static final pe4 g = new pe4("value", o40.o(m0c.p(m1e.class, new gzd(2))));
    public static final xqd h = xqd.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final u79 d = new u79(this, (byte) 3);

    public v1e(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(pe4 pe4Var) {
        m1e m1eVar = (m1e) pe4Var.b(m1e.class);
        if (m1eVar != null) {
            return m1eVar.zza();
        }
        throw new n64("Field has no @Protobuf config");
    }

    @Override // n08
    public final n08 a(pe4 pe4Var, Object obj) {
        c(pe4Var, obj, true);
        return this;
    }

    public final void b(pe4 pe4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(pe4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(pe4 pe4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((j(pe4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    c(pe4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    k(h, pe4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(pe4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((j(pe4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                i(pe4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                h(pe4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(pe4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            m08 m08Var = (m08) this.b.get(obj.getClass());
            if (m08Var != null) {
                k(m08Var, pe4Var, obj, z);
                return;
            }
            lqc lqcVar = (lqc) this.c.get(obj.getClass());
            if (lqcVar != null) {
                u79 u79Var = this.d;
                u79Var.b = false;
                u79Var.d = pe4Var;
                u79Var.c = z;
                lqcVar.a(obj, u79Var);
                return;
            }
            if (obj instanceof z0e) {
                h(pe4Var, ((z0e) obj).zza(), true);
            } else if (obj instanceof Enum) {
                h(pe4Var, ((Enum) obj).ordinal(), true);
            } else {
                k(xqd.g, pe4Var, obj, z);
            }
        }
    }

    @Override // n08
    public final /* synthetic */ n08 d(pe4 pe4Var, boolean z) {
        h(pe4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // n08
    public final /* synthetic */ n08 e(pe4 pe4Var, int i) {
        h(pe4Var, i, true);
        return this;
    }

    @Override // n08
    public final n08 f(pe4 pe4Var, double d) {
        b(pe4Var, d, true);
        return this;
    }

    @Override // n08
    public final /* synthetic */ n08 g(pe4 pe4Var, long j) {
        i(pe4Var, j, true);
        return this;
    }

    public final void h(pe4 pe4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        m1e m1eVar = (m1e) pe4Var.b(m1e.class);
        if (m1eVar == null) {
            throw new n64("Field has no @Protobuf config");
        }
        int ordinal = m1eVar.zzb().ordinal();
        if (ordinal == 0) {
            l(m1eVar.zza() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(m1eVar.zza() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((m1eVar.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void i(pe4 pe4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        m1e m1eVar = (m1e) pe4Var.b(m1e.class);
        if (m1eVar == null) {
            throw new n64("Field has no @Protobuf config");
        }
        int ordinal = m1eVar.zzb().ordinal();
        if (ordinal == 0) {
            l(m1eVar.zza() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(m1eVar.zza() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((m1eVar.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void k(m08 m08Var, pe4 pe4Var, Object obj, boolean z) {
        v96 v96Var = new v96((byte) 3);
        v96Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = v96Var;
            try {
                m08Var.a(obj, this);
                this.a = outputStream;
                long j = v96Var.b;
                v96Var.close();
                if (z && j == 0) {
                    return;
                }
                l((j(pe4Var) << 3) | 2);
                m(j);
                m08Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                v96Var.close();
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
            int i2 = i & xw7.K1;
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
            int i = ((int) j) & xw7.K1;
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
