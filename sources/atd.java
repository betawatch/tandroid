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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class atd implements iv7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final pc4 f = new pc4("key", m00.n(psb.q(rsd.class, new lqd(1))));
    public static final pc4 g = new pc4("value", m00.n(psb.q(rsd.class, new lqd(2))));
    public static final eid h = eid.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final l19 d = new l19(this, (byte) 3);

    public atd(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(pc4 pc4Var) {
        rsd rsdVar = (rsd) pc4Var.b(rsd.class);
        if (rsdVar != null) {
            return rsdVar.zza();
        }
        throw new w44("Field has no @Protobuf config");
    }

    @Override // iv7
    public final iv7 a(pc4 pc4Var, Object obj) {
        c(pc4Var, obj, true);
        return this;
    }

    public final void b(pc4 pc4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(pc4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(pc4 pc4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((j(pc4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    c(pc4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    k(h, pc4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(pc4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((j(pc4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                i(pc4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                h(pc4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(pc4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            hv7 hv7Var = (hv7) this.b.get(obj.getClass());
            if (hv7Var != null) {
                k(hv7Var, pc4Var, obj, z);
                return;
            }
            eic eicVar = (eic) this.c.get(obj.getClass());
            if (eicVar != null) {
                l19 l19Var = this.d;
                l19Var.b = false;
                l19Var.d = pc4Var;
                l19Var.c = z;
                eicVar.a(obj, l19Var);
                return;
            }
            if (obj instanceof dsd) {
                h(pc4Var, ((dsd) obj).zza(), true);
            } else if (obj instanceof Enum) {
                h(pc4Var, ((Enum) obj).ordinal(), true);
            } else {
                k(eid.g, pc4Var, obj, z);
            }
        }
    }

    @Override // iv7
    public final /* synthetic */ iv7 d(pc4 pc4Var, boolean z) {
        h(pc4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // iv7
    public final /* synthetic */ iv7 e(pc4 pc4Var, int i) {
        h(pc4Var, i, true);
        return this;
    }

    @Override // iv7
    public final iv7 f(pc4 pc4Var, double d) {
        b(pc4Var, d, true);
        return this;
    }

    @Override // iv7
    public final /* synthetic */ iv7 g(pc4 pc4Var, long j) {
        i(pc4Var, j, true);
        return this;
    }

    public final void h(pc4 pc4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        rsd rsdVar = (rsd) pc4Var.b(rsd.class);
        if (rsdVar == null) {
            throw new w44("Field has no @Protobuf config");
        }
        int ordinal = rsdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(rsdVar.zza() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(rsdVar.zza() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((rsdVar.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void i(pc4 pc4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        rsd rsdVar = (rsd) pc4Var.b(rsd.class);
        if (rsdVar == null) {
            throw new w44("Field has no @Protobuf config");
        }
        int ordinal = rsdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(rsdVar.zza() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(rsdVar.zza() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((rsdVar.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void k(hv7 hv7Var, pc4 pc4Var, Object obj, boolean z) {
        t56 t56Var = new t56((byte) 3);
        t56Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = t56Var;
            try {
                hv7Var.a(obj, this);
                this.a = outputStream;
                long j = t56Var.b;
                t56Var.close();
                if (z && j == 0) {
                    return;
                }
                l((j(pc4Var) << 3) | 2);
                m(j);
                hv7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                t56Var.close();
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
            int i2 = i & or7.K1;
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
            int i = ((int) j) & or7.K1;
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
