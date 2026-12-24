// default package

import java.lang.reflect.Field;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class jde {
    public Object A;
    public final mp5 a;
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

    public jde(Class cls, String str, Object[] objArr) {
        this.c = cls;
        mp5 mp5Var = new mp5(str, (byte) 4);
        this.a = mp5Var;
        this.b = objArr;
        this.d = mp5Var.b();
        int b = mp5Var.b();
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
        int b2 = mp5Var.b();
        this.f = b2;
        int b3 = mp5Var.b();
        this.g = mp5Var.b();
        this.h = mp5Var.b();
        this.k = mp5Var.b();
        this.j = mp5Var.b();
        this.i = mp5Var.b();
        this.l = mp5Var.b();
        int b4 = mp5Var.b();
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
            nm4.j(o40.l(sb, " not found. Known fields are ", arrays));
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
        mp5 mp5Var = this.a;
        if (mp5Var.b >= mp5Var.c.length()) {
            return false;
        }
        this.s = mp5Var.b();
        int b = mp5Var.b();
        this.t = b;
        int i = b & xw7.d4;
        this.u = i;
        int i2 = this.s;
        if (i2 < this.p) {
            this.p = i2;
        }
        if (i2 > this.q) {
            this.q = i2;
        }
        v0e v0eVar = v0e.s;
        byte b2 = v0eVar.a;
        if (i != b2 && i >= v0e.e.a) {
            byte b3 = v0e.r.a;
        }
        this.r++;
        Class cls = jee.a;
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
            this.v = mp5Var.b();
            int i5 = this.u;
            if (i5 != v0e.b.a + 51 && i5 != v0e.d.a + 51) {
                if (i5 != v0e.c.a + 51 || (i4 & 1) != 1) {
                    return true;
                }
                this.z = c();
            }
            this.y = c();
            return true;
        }
        this.x = b(this.c, (String) c());
        if ((i4 & 1) == 1 && this.u <= v0e.d.a) {
            this.w = mp5Var.b();
        }
        int i6 = this.u;
        if (i6 == v0e.b.a || i6 == v0e.d.a) {
            this.y = this.x.getType();
            return true;
        }
        if (i6 != v0e.f.a && i6 != v0e.r.a) {
            if (i6 != v0e.c.a && i6 != v0e.h.a && i6 != v0e.n.a) {
                if (i6 == v0eVar.a) {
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
