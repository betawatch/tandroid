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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class s19 implements mw7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final hd4 f = new hd4("key", c50.o(c50.n(p19.class, new dz(1))));
    public static final hd4 g = new hd4("value", c50.o(c50.n(p19.class, new dz(2))));
    public static final e06 h = new e06((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final u19 d = new u19(this, (byte) 0);

    public s19(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int k(hd4 hd4Var) {
        p19 p19Var = (p19) hd4Var.b(p19.class);
        if (p19Var != null) {
            return p19Var.tag();
        }
        throw new z44("Field has no @Protobuf config");
    }

    @Override // mw7
    public final mw7 a(hd4 hd4Var, Object obj) {
        i(hd4Var, obj, true);
        return this;
    }

    public final void b(hd4 hd4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((k(hd4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(hd4 hd4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        p19 p19Var = (p19) hd4Var.b(p19.class);
        if (p19Var == null) {
            throw new z44("Field has no @Protobuf config");
        }
        int ordinal = p19Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(p19Var.tag() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(p19Var.tag() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((p19Var.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    @Override // mw7
    public final mw7 d(hd4 hd4Var, boolean z) {
        c(hd4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // mw7
    public final mw7 e(hd4 hd4Var, int i) {
        c(hd4Var, i, true);
        return this;
    }

    @Override // mw7
    public final mw7 f(hd4 hd4Var, double d) {
        b(hd4Var, d, true);
        return this;
    }

    @Override // mw7
    public final mw7 g(hd4 hd4Var, long j) {
        h(hd4Var, j, true);
        return this;
    }

    public final void h(hd4 hd4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        p19 p19Var = (p19) hd4Var.b(p19.class);
        if (p19Var == null) {
            throw new z44("Field has no @Protobuf config");
        }
        int ordinal = p19Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(p19Var.tag() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(p19Var.tag() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((p19Var.tag() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void i(hd4 hd4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((k(hd4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    i(hd4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    j(h, hd4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(hd4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((k(hd4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                h(hd4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                c(hd4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((k(hd4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            lw7 lw7Var = (lw7) this.b.get(obj.getClass());
            if (lw7Var != null) {
                j(lw7Var, hd4Var, obj, z);
                return;
            }
            hkf hkfVar = (hkf) this.c.get(obj.getClass());
            if (hkfVar != null) {
                u19 u19Var = this.d;
                u19Var.b = false;
                u19Var.d = hd4Var;
                u19Var.c = z;
                hkfVar.a(obj, u19Var);
                return;
            }
            if (obj instanceof n19) {
                c(hd4Var, ((n19) obj).a(), true);
            } else if (obj instanceof Enum) {
                c(hd4Var, ((Enum) obj).ordinal(), true);
            } else {
                j(nqg.a, hd4Var, obj, z);
            }
        }
    }

    public final void j(lw7 lw7Var, hd4 hd4Var, Object obj, boolean z) {
        f66 f66Var = new f66((byte) 0);
        f66Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = f66Var;
            try {
                lw7Var.a(obj, this);
                this.a = outputStream;
                long j = f66Var.b;
                f66Var.close();
                if (z && j == 0) {
                    return;
                }
                l((k(hd4Var) << 3) | 2);
                m(j);
                lw7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                f66Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void l(int i) {
        while (true) {
            long j = i & (-128);
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i & ws7.K1);
                return;
            } else {
                outputStream.write((i & ws7.K1) | 128);
                i >>>= 7;
            }
        }
    }

    public final void m(long j) {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & ws7.K1);
                return;
            } else {
                outputStream.write((((int) j) & ws7.K1) | 128);
                j >>>= 7;
            }
        }
    }
}
