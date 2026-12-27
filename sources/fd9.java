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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fd9 implements g68 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final bj4 f = new bj4("key", w50.o(w50.n(bd9.class, new wz(1))));
    public static final bj4 g = new bj4("value", w50.o(w50.n(bd9.class, new wz(2))));
    public static final j96 h = new j96((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final hd9 d = new hd9(this, (byte) 0);

    public fd9(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int k(bj4 bj4Var) {
        bd9 bd9Var = (bd9) bj4Var.b(bd9.class);
        if (bd9Var != null) {
            return bd9Var.tag();
        }
        throw new la4("Field has no @Protobuf config");
    }

    @Override // g68
    public final g68 a(bj4 bj4Var, Object obj) {
        i(bj4Var, obj, true);
        return this;
    }

    public final void b(bj4 bj4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((k(bj4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(bj4 bj4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        bd9 bd9Var = (bd9) bj4Var.b(bd9.class);
        if (bd9Var == null) {
            throw new la4("Field has no @Protobuf config");
        }
        int ordinal = bd9Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(bd9Var.tag() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(bd9Var.tag() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((bd9Var.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    @Override // g68
    public final g68 d(bj4 bj4Var, boolean z) {
        c(bj4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // g68
    public final g68 e(bj4 bj4Var, int i) {
        c(bj4Var, i, true);
        return this;
    }

    @Override // g68
    public final g68 f(bj4 bj4Var, double d) {
        b(bj4Var, d, true);
        return this;
    }

    @Override // g68
    public final g68 g(bj4 bj4Var, long j) {
        h(bj4Var, j, true);
        return this;
    }

    public final void h(bj4 bj4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        bd9 bd9Var = (bd9) bj4Var.b(bd9.class);
        if (bd9Var == null) {
            throw new la4("Field has no @Protobuf config");
        }
        int ordinal = bd9Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(bd9Var.tag() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(bd9Var.tag() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((bd9Var.tag() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void i(bj4 bj4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((k(bj4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    i(bj4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    j(h, bj4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(bj4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((k(bj4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                h(bj4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                c(bj4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((k(bj4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            f68 f68Var = (f68) this.b.get(obj.getClass());
            if (f68Var != null) {
                j(f68Var, bj4Var, obj, z);
                return;
            }
            nge ngeVar = (nge) this.c.get(obj.getClass());
            if (ngeVar != null) {
                hd9 hd9Var = this.d;
                hd9Var.b = false;
                hd9Var.d = bj4Var;
                hd9Var.c = z;
                ngeVar.a(obj, hd9Var);
                return;
            }
            if (obj instanceof zc9) {
                c(bj4Var, ((zc9) obj).a(), true);
            } else if (obj instanceof Enum) {
                c(bj4Var, ((Enum) obj).ordinal(), true);
            } else {
                j(hnf.a, bj4Var, obj, z);
            }
        }
    }

    public final void j(f68 f68Var, bj4 bj4Var, Object obj, boolean z) {
        mf6 mf6Var = new mf6((byte) 0);
        mf6Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = mf6Var;
            try {
                f68Var.a(obj, this);
                this.a = outputStream;
                long j = mf6Var.b;
                mf6Var.close();
                if (z && j == 0) {
                    return;
                }
                l((k(bj4Var) << 3) | 2);
                m(j);
                f68Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                mf6Var.close();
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
                outputStream.write(i & q28.K1);
                return;
            } else {
                outputStream.write((i & q28.K1) | 128);
                i >>>= 7;
            }
        }
    }

    public final void m(long j) {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & q28.K1);
                return;
            } else {
                outputStream.write((((int) j) & q28.K1) | 128);
                j >>>= 7;
            }
        }
    }
}
