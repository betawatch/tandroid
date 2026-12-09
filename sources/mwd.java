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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mwd implements ty7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final ce4 f = new ce4("key", k10.n(kwb.p(dwd.class, new xtd(1))));
    public static final ce4 g = new ce4("value", k10.n(kwb.p(dwd.class, new xtd(2))));
    public static final qld h = qld.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final d59 d = new d59(this, (byte) 3);

    public mwd(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(ce4 ce4Var) {
        dwd dwdVar = (dwd) ce4Var.b(dwd.class);
        if (dwdVar != null) {
            return dwdVar.zza();
        }
        throw new a64("Field has no @Protobuf config");
    }

    @Override // ty7
    public final ty7 a(ce4 ce4Var, Object obj) {
        c(ce4Var, obj, true);
        return this;
    }

    public final void b(ce4 ce4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(ce4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(ce4 ce4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((j(ce4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    c(ce4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    k(h, ce4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(ce4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((j(ce4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                i(ce4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                h(ce4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(ce4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            sy7 sy7Var = (sy7) this.b.get(obj.getClass());
            if (sy7Var != null) {
                k(sy7Var, ce4Var, obj, z);
                return;
            }
            plc plcVar = (plc) this.c.get(obj.getClass());
            if (plcVar != null) {
                d59 d59Var = this.d;
                d59Var.b = false;
                d59Var.d = ce4Var;
                d59Var.c = z;
                plcVar.a(obj, d59Var);
                return;
            }
            if (obj instanceof pvd) {
                h(ce4Var, ((pvd) obj).zza(), true);
            } else if (obj instanceof Enum) {
                h(ce4Var, ((Enum) obj).ordinal(), true);
            } else {
                k(qld.g, ce4Var, obj, z);
            }
        }
    }

    @Override // ty7
    public final /* synthetic */ ty7 d(ce4 ce4Var, boolean z) {
        h(ce4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // ty7
    public final /* synthetic */ ty7 e(ce4 ce4Var, int i) {
        h(ce4Var, i, true);
        return this;
    }

    @Override // ty7
    public final ty7 f(ce4 ce4Var, double d) {
        b(ce4Var, d, true);
        return this;
    }

    @Override // ty7
    public final /* synthetic */ ty7 g(ce4 ce4Var, long j) {
        i(ce4Var, j, true);
        return this;
    }

    public final void h(ce4 ce4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        dwd dwdVar = (dwd) ce4Var.b(dwd.class);
        if (dwdVar == null) {
            throw new a64("Field has no @Protobuf config");
        }
        int ordinal = dwdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(dwdVar.zza() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(dwdVar.zza() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((dwdVar.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void i(ce4 ce4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        dwd dwdVar = (dwd) ce4Var.b(dwd.class);
        if (dwdVar == null) {
            throw new a64("Field has no @Protobuf config");
        }
        int ordinal = dwdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(dwdVar.zza() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(dwdVar.zza() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((dwdVar.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void k(sy7 sy7Var, ce4 ce4Var, Object obj, boolean z) {
        k86 k86Var = new k86((byte) 3);
        k86Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = k86Var;
            try {
                sy7Var.a(obj, this);
                this.a = outputStream;
                long j = k86Var.b;
                k86Var.close();
                if (z && j == 0) {
                    return;
                }
                l((j(ce4Var) << 3) | 2);
                m(j);
                sy7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                k86Var.close();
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
            int i2 = i & dv7.K1;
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
            int i = ((int) j) & dv7.K1;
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
