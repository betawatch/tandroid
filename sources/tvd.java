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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tvd implements ox7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final yd4 f = new yd4("key", f10.n(pvb.p(kvd.class, new ftd(1))));
    public static final yd4 g = new yd4("value", f10.n(pvb.p(kvd.class, new ftd(2))));
    public static final xkd h = xkd.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final s39 d = new s39(this, (byte) 3);

    public tvd(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(yd4 yd4Var) {
        kvd kvdVar = (kvd) yd4Var.b(kvd.class);
        if (kvdVar != null) {
            return kvdVar.zza();
        }
        throw new w54("Field has no @Protobuf config");
    }

    @Override // ox7
    public final ox7 a(yd4 yd4Var, Object obj) {
        c(yd4Var, obj, true);
        return this;
    }

    public final void b(yd4 yd4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(yd4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(yd4 yd4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((j(yd4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    c(yd4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    k(h, yd4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(yd4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((j(yd4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                i(yd4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                h(yd4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(yd4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            nx7 nx7Var = (nx7) this.b.get(obj.getClass());
            if (nx7Var != null) {
                k(nx7Var, yd4Var, obj, z);
                return;
            }
            vkc vkcVar = (vkc) this.c.get(obj.getClass());
            if (vkcVar != null) {
                s39 s39Var = this.d;
                s39Var.b = false;
                s39Var.d = yd4Var;
                s39Var.c = z;
                vkcVar.a(obj, s39Var);
                return;
            }
            if (obj instanceof xud) {
                h(yd4Var, ((xud) obj).zza(), true);
            } else if (obj instanceof Enum) {
                h(yd4Var, ((Enum) obj).ordinal(), true);
            } else {
                k(xkd.g, yd4Var, obj, z);
            }
        }
    }

    @Override // ox7
    public final /* synthetic */ ox7 d(yd4 yd4Var, boolean z) {
        h(yd4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // ox7
    public final /* synthetic */ ox7 e(yd4 yd4Var, int i) {
        h(yd4Var, i, true);
        return this;
    }

    @Override // ox7
    public final ox7 f(yd4 yd4Var, double d) {
        b(yd4Var, d, true);
        return this;
    }

    @Override // ox7
    public final /* synthetic */ ox7 g(yd4 yd4Var, long j) {
        i(yd4Var, j, true);
        return this;
    }

    public final void h(yd4 yd4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        kvd kvdVar = (kvd) yd4Var.b(kvd.class);
        if (kvdVar == null) {
            throw new w54("Field has no @Protobuf config");
        }
        int ordinal = kvdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(kvdVar.zza() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(kvdVar.zza() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((kvdVar.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void i(yd4 yd4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        kvd kvdVar = (kvd) yd4Var.b(kvd.class);
        if (kvdVar == null) {
            throw new w54("Field has no @Protobuf config");
        }
        int ordinal = kvdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(kvdVar.zza() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(kvdVar.zza() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((kvdVar.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void k(nx7 nx7Var, yd4 yd4Var, Object obj, boolean z) {
        d76 d76Var = new d76((byte) 3);
        d76Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = d76Var;
            try {
                nx7Var.a(obj, this);
                this.a = outputStream;
                long j = d76Var.b;
                d76Var.close();
                if (z && j == 0) {
                    return;
                }
                l((j(yd4Var) << 3) | 2);
                m(j);
                nx7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                d76Var.close();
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
            int i2 = i & yt7.K1;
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
            int i = ((int) j) & yt7.K1;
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
