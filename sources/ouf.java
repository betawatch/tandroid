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
public final class ouf implements u68 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final cj4 f = new cj4("key", w50.o(kuf.h(euf.class, new zrf(1))));
    public static final cj4 g = new cj4("value", w50.o(kuf.h(euf.class, new zrf(2))));
    public static final ujf h = ujf.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final he9 d = new he9(this, (byte) 3);

    public ouf(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(cj4 cj4Var) {
        euf eufVar = (euf) cj4Var.b(euf.class);
        if (eufVar != null) {
            return eufVar.zza();
        }
        throw new ma4("Field has no @Protobuf config");
    }

    @Override // u68
    public final u68 a(cj4 cj4Var, Object obj) {
        c(cj4Var, obj, true);
        return this;
    }

    public final void b(cj4 cj4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(cj4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(cj4 cj4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((j(cj4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    c(cj4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    k(h, cj4Var, (Map.Entry) it2.next(), false);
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
                l((j(cj4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                i(cj4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                h(cj4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(cj4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            t68 t68Var = (t68) this.b.get(obj.getClass());
            if (t68Var != null) {
                k(t68Var, cj4Var, obj, z);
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
            if (obj instanceof rtf) {
                h(cj4Var, ((rtf) obj).zza(), true);
            } else if (obj instanceof Enum) {
                h(cj4Var, ((Enum) obj).ordinal(), true);
            } else {
                k(ujf.g, cj4Var, obj, z);
            }
        }
    }

    @Override // u68
    public final /* synthetic */ u68 d(cj4 cj4Var, boolean z) {
        h(cj4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // u68
    public final /* synthetic */ u68 e(cj4 cj4Var, int i) {
        h(cj4Var, i, true);
        return this;
    }

    @Override // u68
    public final u68 f(cj4 cj4Var, double d) {
        b(cj4Var, d, true);
        return this;
    }

    @Override // u68
    public final /* synthetic */ u68 g(cj4 cj4Var, long j) {
        i(cj4Var, j, true);
        return this;
    }

    public final void h(cj4 cj4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        euf eufVar = (euf) cj4Var.b(euf.class);
        if (eufVar == null) {
            throw new ma4("Field has no @Protobuf config");
        }
        int ordinal = eufVar.zzb().ordinal();
        if (ordinal == 0) {
            l(eufVar.zza() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(eufVar.zza() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((eufVar.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void i(cj4 cj4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        euf eufVar = (euf) cj4Var.b(euf.class);
        if (eufVar == null) {
            throw new ma4("Field has no @Protobuf config");
        }
        int ordinal = eufVar.zzb().ordinal();
        if (ordinal == 0) {
            l(eufVar.zza() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(eufVar.zza() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((eufVar.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void k(t68 t68Var, cj4 cj4Var, Object obj, boolean z) {
        of6 of6Var = new of6((byte) 3);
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
                l((j(cj4Var) << 3) | 2);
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
            int i2 = i & e38.K1;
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
            int i = ((int) j) & e38.K1;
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
