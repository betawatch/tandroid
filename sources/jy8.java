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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jy8 implements wt7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final ob4 f = new ob4("key", b50.o(b50.n(gy8.class, new cz(1))));
    public static final ob4 g = new ob4("value", b50.o(b50.n(gy8.class, new cz(2))));
    public static final cy5 h = new cy5((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final ly8 d = new ly8(this, (byte) 0);

    public jy8(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int k(ob4 ob4Var) {
        gy8 gy8Var = (gy8) ob4Var.b(gy8.class);
        if (gy8Var != null) {
            return gy8Var.tag();
        }
        throw new h34("Field has no @Protobuf config");
    }

    @Override // wt7
    public final wt7 a(ob4 ob4Var, Object obj) {
        i(ob4Var, obj, true);
        return this;
    }

    public final void b(ob4 ob4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((k(ob4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(ob4 ob4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        gy8 gy8Var = (gy8) ob4Var.b(gy8.class);
        if (gy8Var == null) {
            throw new h34("Field has no @Protobuf config");
        }
        int ordinal = gy8Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(gy8Var.tag() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(gy8Var.tag() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((gy8Var.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    @Override // wt7
    public final wt7 d(ob4 ob4Var, boolean z) {
        c(ob4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // wt7
    public final wt7 e(ob4 ob4Var, int i) {
        c(ob4Var, i, true);
        return this;
    }

    @Override // wt7
    public final wt7 f(ob4 ob4Var, double d) {
        b(ob4Var, d, true);
        return this;
    }

    @Override // wt7
    public final wt7 g(ob4 ob4Var, long j) {
        h(ob4Var, j, true);
        return this;
    }

    public final void h(ob4 ob4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        gy8 gy8Var = (gy8) ob4Var.b(gy8.class);
        if (gy8Var == null) {
            throw new h34("Field has no @Protobuf config");
        }
        int ordinal = gy8Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(gy8Var.tag() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(gy8Var.tag() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((gy8Var.tag() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void i(ob4 ob4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((k(ob4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    i(ob4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    j(h, ob4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(ob4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((k(ob4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                h(ob4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                c(ob4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((k(ob4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            vt7 vt7Var = (vt7) this.b.get(obj.getClass());
            if (vt7Var != null) {
                j(vt7Var, ob4Var, obj, z);
                return;
            }
            gkf gkfVar = (gkf) this.c.get(obj.getClass());
            if (gkfVar != null) {
                ly8 ly8Var = this.d;
                ly8Var.b = false;
                ly8Var.d = ob4Var;
                ly8Var.c = z;
                gkfVar.a(obj, ly8Var);
                return;
            }
            if (obj instanceof ey8) {
                c(ob4Var, ((ey8) obj).a(), true);
            } else if (obj instanceof Enum) {
                c(ob4Var, ((Enum) obj).ordinal(), true);
            } else {
                j(cqg.a, ob4Var, obj, z);
            }
        }
    }

    public final void j(vt7 vt7Var, ob4 ob4Var, Object obj, boolean z) {
        a46 a46Var = new a46((byte) 0);
        a46Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = a46Var;
            try {
                vt7Var.a(obj, this);
                this.a = outputStream;
                long j = a46Var.b;
                a46Var.close();
                if (z && j == 0) {
                    return;
                }
                l((k(ob4Var) << 3) | 2);
                m(j);
                vt7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                a46Var.close();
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
                outputStream.write(i & jq7.K1);
                return;
            } else {
                outputStream.write((i & jq7.K1) | 128);
                i >>>= 7;
            }
        }
    }

    public final void m(long j) {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & jq7.K1);
                return;
            } else {
                outputStream.write((((int) j) & jq7.K1) | 128);
                j >>>= 7;
            }
        }
    }
}
