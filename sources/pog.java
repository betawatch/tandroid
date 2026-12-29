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
public final class pog implements t08 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final lf4 f = new lf4("key", h50.o(zkg.h(gog.class, new bmg(1))));
    public static final lf4 g = new lf4("value", h50.o(zkg.h(gog.class, new bmg(2))));
    public static final vdg h = vdg.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final c79 d = new c79(this, (byte) 3);

    public pog(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(lf4 lf4Var) {
        gog gogVar = (gog) lf4Var.b(gog.class);
        if (gogVar != null) {
            return gogVar.zza();
        }
        throw new x64("Field has no @Protobuf config");
    }

    @Override // t08
    public final t08 a(lf4 lf4Var, Object obj) {
        c(lf4Var, obj, true);
        return this;
    }

    public final void b(lf4 lf4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(lf4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(lf4 lf4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((j(lf4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    c(lf4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    k(h, lf4Var, (Map.Entry) it2.next(), false);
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
                l((j(lf4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                i(lf4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                h(lf4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(lf4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            s08 s08Var = (s08) this.b.get(obj.getClass());
            if (s08Var != null) {
                k(s08Var, lf4Var, obj, z);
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
            if (obj instanceof tng) {
                h(lf4Var, ((tng) obj).zza(), true);
            } else if (obj instanceof Enum) {
                h(lf4Var, ((Enum) obj).ordinal(), true);
            } else {
                k(vdg.g, lf4Var, obj, z);
            }
        }
    }

    @Override // t08
    public final /* synthetic */ t08 d(lf4 lf4Var, boolean z) {
        h(lf4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // t08
    public final /* synthetic */ t08 e(lf4 lf4Var, int i) {
        h(lf4Var, i, true);
        return this;
    }

    @Override // t08
    public final t08 f(lf4 lf4Var, double d) {
        b(lf4Var, d, true);
        return this;
    }

    @Override // t08
    public final /* synthetic */ t08 g(lf4 lf4Var, long j) {
        i(lf4Var, j, true);
        return this;
    }

    public final void h(lf4 lf4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        gog gogVar = (gog) lf4Var.b(gog.class);
        if (gogVar == null) {
            throw new x64("Field has no @Protobuf config");
        }
        int ordinal = gogVar.zzb().ordinal();
        if (ordinal == 0) {
            l(gogVar.zza() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(gogVar.zza() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((gogVar.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void i(lf4 lf4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        gog gogVar = (gog) lf4Var.b(gog.class);
        if (gogVar == null) {
            throw new x64("Field has no @Protobuf config");
        }
        int ordinal = gogVar.zzb().ordinal();
        if (ordinal == 0) {
            l(gogVar.zza() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(gogVar.zza() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((gogVar.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void k(s08 s08Var, lf4 lf4Var, Object obj, boolean z) {
        q96 q96Var = new q96((byte) 3);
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
                l((j(lf4Var) << 3) | 2);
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
            int i2 = i & ex7.K1;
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
            int i = ((int) j) & ex7.K1;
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
