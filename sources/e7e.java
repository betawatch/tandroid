// default package

import java.lang.reflect.Field;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class e7e {
    public Object A;
    public final sm5 a;
    public final Object[] b;
    public final Class c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int[] m;
    public int n;
    public int o;
    public int p = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int q = TLObject.FLAG_31;
    public int r = 0;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public Field x;
    public Object y;
    public Object z;

    public e7e(Class cls, String str, Object[] objArr) {
        this.c = cls;
        sm5 sm5Var = new sm5(str, (byte) 4);
        this.a = sm5Var;
        this.b = objArr;
        this.d = sm5Var.b();
        int b = sm5Var.b();
        this.e = b;
        if (b == 0) {
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.k = 0;
            this.j = 0;
            this.l = 0;
            this.m = null;
            return;
        }
        int b2 = sm5Var.b();
        this.f = b2;
        int b3 = sm5Var.b();
        this.g = sm5Var.b();
        this.h = sm5Var.b();
        this.k = sm5Var.b();
        this.j = sm5Var.b();
        this.i = sm5Var.b();
        this.l = sm5Var.b();
        int b4 = sm5Var.b();
        this.m = b4 != 0 ? new int[b4] : null;
        this.n = (b2 << 1) + b3;
    }

    public static Field b(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(arrays).length() + name.length() + String.valueOf(str).length() + 40);
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            ol4.i(a10.k(sb, " not found. Known fields are ", arrays));
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d9, code lost:
    
        if ((r8.t & 2048) == 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00dd, code lost:
    
        if ((r1 & 1) == 1) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        sm5 sm5Var = this.a;
        if (sm5Var.b >= sm5Var.c.length()) {
            return false;
        }
        this.s = sm5Var.b();
        int b = sm5Var.b();
        this.t = b;
        int i = b & rt7.d4;
        this.u = i;
        int i2 = this.s;
        if (i2 < this.p) {
            this.p = i2;
        }
        if (i2 > this.q) {
            this.q = i2;
        }
        oud oudVar = oud.s;
        byte b2 = oudVar.a;
        if (i != b2 && i >= oud.e.a) {
            byte b3 = oud.r.a;
        }
        this.r++;
        Class cls = e8e.a;
        if ((b & 1024) != 0) {
            int i3 = this.o;
            this.o = i3 + 1;
            this.m[i3] = i2;
        }
        this.y = null;
        this.z = null;
        this.A = null;
        int i4 = this.d;
        if (i > b2) {
            this.v = sm5Var.b();
            int i5 = this.u;
            if (i5 != oud.b.a + 51 && i5 != oud.d.a + 51) {
                if (i5 != oud.c.a + 51 || (i4 & 1) != 1) {
                    return true;
                }
                this.z = c();
            }
            this.y = c();
            return true;
        }
        this.x = b(this.c, (String) c());
        if ((i4 & 1) == 1 && this.u <= oud.d.a) {
            this.w = sm5Var.b();
        }
        int i6 = this.u;
        if (i6 == oud.b.a || i6 == oud.d.a) {
            this.y = this.x.getType();
            return true;
        }
        if (i6 != oud.f.a && i6 != oud.r.a) {
            if (i6 != oud.c.a && i6 != oud.h.a && i6 != oud.n.a) {
                if (i6 == oudVar.a) {
                    this.A = c();
                }
                return true;
            }
            this.z = c();
        }
        this.y = c();
        return true;
        return true;
    }

    public final Object c() {
        int i = this.n;
        this.n = i + 1;
        return this.b[i];
    }
}
