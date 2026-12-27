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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fe9 implements u68 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final cj4 f = new cj4("key", w50.o(w50.n(be9.class, new wz(1))));
    public static final cj4 g = new cj4("value", w50.o(w50.n(be9.class, new wz(2))));
    public static final l96 h = new l96((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final he9 d = new he9(this, (byte) 0);

    public fe9(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int k(cj4 cj4Var) {
        be9 be9Var = (be9) cj4Var.b(be9.class);
        if (be9Var != null) {
            return be9Var.tag();
        }
        throw new ma4("Field has no @Protobuf config");
    }

    @Override // u68
    public final u68 a(cj4 cj4Var, Object obj) {
        i(cj4Var, obj, true);
        return this;
    }

    public final void b(cj4 cj4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((k(cj4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(cj4 cj4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        be9 be9Var = (be9) cj4Var.b(be9.class);
        if (be9Var == null) {
            throw new ma4("Field has no @Protobuf config");
        }
        int ordinal = be9Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(be9Var.tag() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(be9Var.tag() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((be9Var.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    @Override // u68
    public final u68 d(cj4 cj4Var, boolean z) {
        c(cj4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // u68
    public final u68 e(cj4 cj4Var, int i) {
        c(cj4Var, i, true);
        return this;
    }

    @Override // u68
    public final u68 f(cj4 cj4Var, double d) {
        b(cj4Var, d, true);
        return this;
    }

    @Override // u68
    public final u68 g(cj4 cj4Var, long j) {
        h(cj4Var, j, true);
        return this;
    }

    public final void h(cj4 cj4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        be9 be9Var = (be9) cj4Var.b(be9.class);
        if (be9Var == null) {
            throw new ma4("Field has no @Protobuf config");
        }
        int ordinal = be9Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(be9Var.tag() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(be9Var.tag() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((be9Var.tag() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void i(cj4 cj4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((k(cj4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    i(cj4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    j(h, cj4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(cj4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((k(cj4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                h(cj4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                c(cj4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((k(cj4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            t68 t68Var = (t68) this.b.get(obj.getClass());
            if (t68Var != null) {
                j(t68Var, cj4Var, obj, z);
                return;
            }
            zhe zheVar = (zhe) this.c.get(obj.getClass());
            if (zheVar != null) {
                he9 he9Var = this.d;
                he9Var.b = false;
                he9Var.d = cj4Var;
                he9Var.c = z;
                zheVar.a(obj, he9Var);
                return;
            }
            if (obj instanceof zd9) {
                c(cj4Var, ((zd9) obj).a(), true);
            } else if (obj instanceof Enum) {
                c(cj4Var, ((Enum) obj).ordinal(), true);
            } else {
                j(sof.a, cj4Var, obj, z);
            }
        }
    }

    public final void j(t68 t68Var, cj4 cj4Var, Object obj, boolean z) {
        of6 of6Var = new of6((byte) 0);
        of6Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = of6Var;
            try {
                t68Var.a(obj, this);
                this.a = outputStream;
                long j = of6Var.b;
                of6Var.close();
                if (z && j == 0) {
                    return;
                }
                l((k(cj4Var) << 3) | 2);
                m(j);
                t68Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                of6Var.close();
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
                outputStream.write(i & e38.K1);
                return;
            } else {
                outputStream.write((i & e38.K1) | 128);
                i >>>= 7;
            }
        }
    }

    public final void m(long j) {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & e38.K1);
                return;
            } else {
                outputStream.write((((int) j) & e38.K1) | 128);
                j >>>= 7;
            }
        }
    }
}
