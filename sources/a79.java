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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class a79 implements t08 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final lf4 f = new lf4("key", h50.o(h50.n(w69.class, new hz(1))));
    public static final lf4 g = new lf4("value", h50.o(h50.n(w69.class, new hz(2))));
    public static final p36 h = new p36((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final c79 d = new c79(this, (byte) 0);

    public a79(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int k(lf4 lf4Var) {
        w69 w69Var = (w69) lf4Var.b(w69.class);
        if (w69Var != null) {
            return w69Var.tag();
        }
        throw new x64("Field has no @Protobuf config");
    }

    @Override // t08
    public final t08 a(lf4 lf4Var, Object obj) {
        i(lf4Var, obj, true);
        return this;
    }

    public final void b(lf4 lf4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((k(lf4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(lf4 lf4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        w69 w69Var = (w69) lf4Var.b(w69.class);
        if (w69Var == null) {
            throw new x64("Field has no @Protobuf config");
        }
        int ordinal = w69Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(w69Var.tag() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(w69Var.tag() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((w69Var.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    @Override // t08
    public final t08 d(lf4 lf4Var, boolean z) {
        c(lf4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // t08
    public final t08 e(lf4 lf4Var, int i) {
        c(lf4Var, i, true);
        return this;
    }

    @Override // t08
    public final t08 f(lf4 lf4Var, double d) {
        b(lf4Var, d, true);
        return this;
    }

    @Override // t08
    public final t08 g(lf4 lf4Var, long j) {
        h(lf4Var, j, true);
        return this;
    }

    public final void h(lf4 lf4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        w69 w69Var = (w69) lf4Var.b(w69.class);
        if (w69Var == null) {
            throw new x64("Field has no @Protobuf config");
        }
        int ordinal = w69Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(w69Var.tag() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(w69Var.tag() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((w69Var.tag() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void i(lf4 lf4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((k(lf4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    i(lf4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    j(h, lf4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(lf4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((k(lf4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                h(lf4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                c(lf4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((k(lf4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            s08 s08Var = (s08) this.b.get(obj.getClass());
            if (s08Var != null) {
                j(s08Var, lf4Var, obj, z);
                return;
            }
            dcf dcfVar = (dcf) this.c.get(obj.getClass());
            if (dcfVar != null) {
                c79 c79Var = this.d;
                c79Var.b = false;
                c79Var.d = lf4Var;
                c79Var.c = z;
                dcfVar.a(obj, c79Var);
                return;
            }
            if (obj instanceof u69) {
                c(lf4Var, ((u69) obj).a(), true);
            } else if (obj instanceof Enum) {
                c(lf4Var, ((Enum) obj).ordinal(), true);
            } else {
                j(sig.a, lf4Var, obj, z);
            }
        }
    }

    public final void j(s08 s08Var, lf4 lf4Var, Object obj, boolean z) {
        q96 q96Var = new q96((byte) 0);
        q96Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = q96Var;
            try {
                s08Var.a(obj, this);
                this.a = outputStream;
                long j = q96Var.b;
                q96Var.close();
                if (z && j == 0) {
                    return;
                }
                l((k(lf4Var) << 3) | 2);
                m(j);
                s08Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                q96Var.close();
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
                outputStream.write(i & ex7.K1);
                return;
            } else {
                outputStream.write((i & ex7.K1) | 128);
                i >>>= 7;
            }
        }
    }

    public final void m(long j) {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & ex7.K1);
                return;
            } else {
                outputStream.write((((int) j) & ex7.K1) | 128);
                j >>>= 7;
            }
        }
    }
}
