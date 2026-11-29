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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fz8 implements ft7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final vb4 f = new vb4("key", b10.n(b10.m(cz8.class, new wy(1))));
    public static final vb4 g = new vb4("value", b10.n(b10.m(cz8.class, new wy(2))));
    public static final oy5 h = new oy5((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final hz8 d = new hz8(this, (byte) 0);

    public fz8(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int k(vb4 vb4Var) {
        cz8 cz8Var = (cz8) vb4Var.b(cz8.class);
        if (cz8Var != null) {
            return cz8Var.tag();
        }
        throw new t44("Field has no @Protobuf config");
    }

    @Override // ft7
    public final ft7 a(vb4 vb4Var, Object obj) {
        i(vb4Var, obj, true);
        return this;
    }

    public final void b(vb4 vb4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((k(vb4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(vb4 vb4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        cz8 cz8Var = (cz8) vb4Var.b(cz8.class);
        if (cz8Var == null) {
            throw new t44("Field has no @Protobuf config");
        }
        int ordinal = cz8Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(cz8Var.tag() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(cz8Var.tag() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((cz8Var.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    @Override // ft7
    public final ft7 d(vb4 vb4Var, boolean z) {
        c(vb4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // ft7
    public final ft7 e(vb4 vb4Var, int i) {
        c(vb4Var, i, true);
        return this;
    }

    @Override // ft7
    public final ft7 f(vb4 vb4Var, double d) {
        b(vb4Var, d, true);
        return this;
    }

    @Override // ft7
    public final ft7 g(vb4 vb4Var, long j) {
        h(vb4Var, j, true);
        return this;
    }

    public final void h(vb4 vb4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        cz8 cz8Var = (cz8) vb4Var.b(cz8.class);
        if (cz8Var == null) {
            throw new t44("Field has no @Protobuf config");
        }
        int ordinal = cz8Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(cz8Var.tag() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(cz8Var.tag() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((cz8Var.tag() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void i(vb4 vb4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((k(vb4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    i(vb4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    j(h, vb4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(vb4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((k(vb4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                h(vb4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                c(vb4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((k(vb4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            et7 et7Var = (et7) this.b.get(obj.getClass());
            if (et7Var != null) {
                j(et7Var, vb4Var, obj, z);
                return;
            }
            agc agcVar = (agc) this.c.get(obj.getClass());
            if (agcVar != null) {
                hz8 hz8Var = this.d;
                hz8Var.b = false;
                hz8Var.d = vb4Var;
                hz8Var.c = z;
                agcVar.a(obj, hz8Var);
                return;
            }
            if (obj instanceof az8) {
                c(vb4Var, ((az8) obj).a(), true);
            } else if (obj instanceof Enum) {
                c(vb4Var, ((Enum) obj).ordinal(), true);
            } else {
                j(nkd.a, vb4Var, obj, z);
            }
        }
    }

    public final void j(et7 et7Var, vb4 vb4Var, Object obj, boolean z) {
        o46 o46Var = new o46((byte) 0);
        o46Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = o46Var;
            try {
                et7Var.a(obj, this);
                this.a = outputStream;
                long j = o46Var.b;
                o46Var.close();
                if (z && j == 0) {
                    return;
                }
                l((k(vb4Var) << 3) | 2);
                m(j);
                et7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                o46Var.close();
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
                outputStream.write(i & op7.K1);
                return;
            } else {
                outputStream.write((i & op7.K1) | 128);
                i >>>= 7;
            }
        }
    }

    public final void m(long j) {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & op7.K1);
                return;
            } else {
                outputStream.write((((int) j) & op7.K1) | 128);
                j >>>= 7;
            }
        }
    }
}
