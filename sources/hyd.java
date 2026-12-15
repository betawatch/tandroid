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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hyd implements gz7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final re4 f = new re4("key", o40.o(j4c.p(xxd.class, new svd(1))));
    public static final re4 g = new re4("value", o40.o(j4c.p(xxd.class, new svd(2))));
    public static final lnd h = lnd.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final x59 d = new x59(this, (byte) 3);

    public hyd(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(re4 re4Var) {
        xxd xxdVar = (xxd) re4Var.b(xxd.class);
        if (xxdVar != null) {
            return xxdVar.zza();
        }
        throw new o64("Field has no @Protobuf config");
    }

    @Override // gz7
    public final gz7 a(re4 re4Var, Object obj) {
        c(re4Var, obj, true);
        return this;
    }

    public final void b(re4 re4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(re4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(re4 re4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((j(re4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    c(re4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    k(h, re4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(re4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((j(re4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                i(re4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                h(re4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(re4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            fz7 fz7Var = (fz7) this.b.get(obj.getClass());
            if (fz7Var != null) {
                k(fz7Var, re4Var, obj, z);
                return;
            }
            gnc gncVar = (gnc) this.c.get(obj.getClass());
            if (gncVar != null) {
                x59 x59Var = this.d;
                x59Var.b = false;
                x59Var.d = re4Var;
                x59Var.c = z;
                gncVar.a(obj, x59Var);
                return;
            }
            if (obj instanceof kxd) {
                h(re4Var, ((kxd) obj).zza(), true);
            } else if (obj instanceof Enum) {
                h(re4Var, ((Enum) obj).ordinal(), true);
            } else {
                k(lnd.g, re4Var, obj, z);
            }
        }
    }

    @Override // gz7
    public final /* synthetic */ gz7 d(re4 re4Var, boolean z) {
        h(re4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // gz7
    public final /* synthetic */ gz7 e(re4 re4Var, int i) {
        h(re4Var, i, true);
        return this;
    }

    @Override // gz7
    public final gz7 f(re4 re4Var, double d) {
        b(re4Var, d, true);
        return this;
    }

    @Override // gz7
    public final /* synthetic */ gz7 g(re4 re4Var, long j) {
        i(re4Var, j, true);
        return this;
    }

    public final void h(re4 re4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        xxd xxdVar = (xxd) re4Var.b(xxd.class);
        if (xxdVar == null) {
            throw new o64("Field has no @Protobuf config");
        }
        int ordinal = xxdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(xxdVar.zza() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(xxdVar.zza() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((xxdVar.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void i(re4 re4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        xxd xxdVar = (xxd) re4Var.b(xxd.class);
        if (xxdVar == null) {
            throw new o64("Field has no @Protobuf config");
        }
        int ordinal = xxdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(xxdVar.zza() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(xxdVar.zza() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((xxdVar.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void k(fz7 fz7Var, re4 re4Var, Object obj, boolean z) {
        g96 g96Var = new g96((byte) 3);
        g96Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = g96Var;
            try {
                fz7Var.a(obj, this);
                this.a = outputStream;
                long j = g96Var.b;
                g96Var.close();
                if (z && j == 0) {
                    return;
                }
                l((j(re4Var) << 3) | 2);
                m(j);
                fz7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                g96Var.close();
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
            int i2 = i & rv7.K1;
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
            int i = ((int) j) & rv7.K1;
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
