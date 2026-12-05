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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ovd implements hx7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final ud4 f = new ud4("key", a10.n(wub.q(fvd.class, new atd(1))));
    public static final ud4 g = new ud4("value", a10.n(wub.q(fvd.class, new atd(2))));
    public static final skd h = skd.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final j39 d = new j39(this, (byte) 3);

    public ovd(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(ud4 ud4Var) {
        fvd fvdVar = (fvd) ud4Var.b(fvd.class);
        if (fvdVar != null) {
            return fvdVar.zza();
        }
        throw new s54("Field has no @Protobuf config");
    }

    @Override // hx7
    public final hx7 a(ud4 ud4Var, Object obj) {
        c(ud4Var, obj, true);
        return this;
    }

    public final void b(ud4 ud4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(ud4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(ud4 ud4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((j(ud4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    c(ud4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    k(h, ud4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(ud4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((j(ud4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                i(ud4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                h(ud4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(ud4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            gx7 gx7Var = (gx7) this.b.get(obj.getClass());
            if (gx7Var != null) {
                k(gx7Var, ud4Var, obj, z);
                return;
            }
            okc okcVar = (okc) this.c.get(obj.getClass());
            if (okcVar != null) {
                j39 j39Var = this.d;
                j39Var.b = false;
                j39Var.d = ud4Var;
                j39Var.c = z;
                okcVar.a(obj, j39Var);
                return;
            }
            if (obj instanceof sud) {
                h(ud4Var, ((sud) obj).zza(), true);
            } else if (obj instanceof Enum) {
                h(ud4Var, ((Enum) obj).ordinal(), true);
            } else {
                k(skd.g, ud4Var, obj, z);
            }
        }
    }

    @Override // hx7
    public final /* synthetic */ hx7 d(ud4 ud4Var, boolean z) {
        h(ud4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // hx7
    public final /* synthetic */ hx7 e(ud4 ud4Var, int i) {
        h(ud4Var, i, true);
        return this;
    }

    @Override // hx7
    public final hx7 f(ud4 ud4Var, double d) {
        b(ud4Var, d, true);
        return this;
    }

    @Override // hx7
    public final /* synthetic */ hx7 g(ud4 ud4Var, long j) {
        i(ud4Var, j, true);
        return this;
    }

    public final void h(ud4 ud4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        fvd fvdVar = (fvd) ud4Var.b(fvd.class);
        if (fvdVar == null) {
            throw new s54("Field has no @Protobuf config");
        }
        int ordinal = fvdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(fvdVar.zza() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(fvdVar.zza() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((fvdVar.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void i(ud4 ud4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        fvd fvdVar = (fvd) ud4Var.b(fvd.class);
        if (fvdVar == null) {
            throw new s54("Field has no @Protobuf config");
        }
        int ordinal = fvdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(fvdVar.zza() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(fvdVar.zza() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((fvdVar.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void k(gx7 gx7Var, ud4 ud4Var, Object obj, boolean z) {
        y66 y66Var = new y66((byte) 3);
        y66Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = y66Var;
            try {
                gx7Var.a(obj, this);
                this.a = outputStream;
                long j = y66Var.b;
                y66Var.close();
                if (z && j == 0) {
                    return;
                }
                l((j(ud4Var) << 3) | 2);
                m(j);
                gx7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                y66Var.close();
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
            int i2 = i & rt7.K1;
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
            int i = ((int) j) & rt7.K1;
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
