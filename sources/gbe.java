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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gbe implements z68 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final jj4 f = new jj4("key", y50.o(xyb.p(xae.class, new s8e(1))));
    public static final jj4 g = new jj4("value", y50.o(xyb.p(xae.class, new s8e(2))));
    public static final n0e h = n0e.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final ke9 d = new ke9(this, (byte) 3);

    public gbe(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(jj4 jj4Var) {
        xae xaeVar = (xae) jj4Var.b(xae.class);
        if (xaeVar != null) {
            return xaeVar.zza();
        }
        throw new sa4("Field has no @Protobuf config");
    }

    @Override // z68
    public final z68 a(jj4 jj4Var, Object obj) {
        c(jj4Var, obj, true);
        return this;
    }

    public final void b(jj4 jj4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(jj4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(jj4 jj4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((j(jj4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    c(jj4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    k(h, jj4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(jj4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((j(jj4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                i(jj4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                h(jj4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(jj4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            y68 y68Var = (y68) this.b.get(obj.getClass());
            if (y68Var != null) {
                k(y68Var, jj4Var, obj, z);
                return;
            }
            tyc tycVar = (tyc) this.c.get(obj.getClass());
            if (tycVar != null) {
                ke9 ke9Var = this.d;
                ke9Var.b = false;
                ke9Var.d = jj4Var;
                ke9Var.c = z;
                tycVar.a(obj, ke9Var);
                return;
            }
            if (obj instanceof kae) {
                h(jj4Var, ((kae) obj).zza(), true);
            } else if (obj instanceof Enum) {
                h(jj4Var, ((Enum) obj).ordinal(), true);
            } else {
                k(n0e.g, jj4Var, obj, z);
            }
        }
    }

    @Override // z68
    public final /* synthetic */ z68 d(jj4 jj4Var, boolean z) {
        h(jj4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // z68
    public final /* synthetic */ z68 e(jj4 jj4Var, int i) {
        h(jj4Var, i, true);
        return this;
    }

    @Override // z68
    public final z68 f(jj4 jj4Var, double d) {
        b(jj4Var, d, true);
        return this;
    }

    @Override // z68
    public final /* synthetic */ z68 g(jj4 jj4Var, long j) {
        i(jj4Var, j, true);
        return this;
    }

    public final void h(jj4 jj4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        xae xaeVar = (xae) jj4Var.b(xae.class);
        if (xaeVar == null) {
            throw new sa4("Field has no @Protobuf config");
        }
        int ordinal = xaeVar.zzb().ordinal();
        if (ordinal == 0) {
            l(xaeVar.zza() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(xaeVar.zza() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((xaeVar.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void i(jj4 jj4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        xae xaeVar = (xae) jj4Var.b(xae.class);
        if (xaeVar == null) {
            throw new sa4("Field has no @Protobuf config");
        }
        int ordinal = xaeVar.zzb().ordinal();
        if (ordinal == 0) {
            l(xaeVar.zza() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(xaeVar.zza() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((xaeVar.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void k(y68 y68Var, jj4 jj4Var, Object obj, boolean z) {
        wf6 wf6Var = new wf6((byte) 3);
        wf6Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = wf6Var;
            try {
                y68Var.a(obj, this);
                this.a = outputStream;
                long j = wf6Var.b;
                wf6Var.close();
                if (z && j == 0) {
                    return;
                }
                l((j(jj4Var) << 3) | 2);
                m(j);
                y68Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                wf6Var.close();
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
            int i2 = i & j38.K1;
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
            int i = ((int) j) & j38.K1;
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
