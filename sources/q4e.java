// default package

import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class q4e {
    public boolean A;
    public up9 B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public HashMap H;
    public HashSet I;
    public int e;
    public int f;
    public int g;
    public int h;
    public up9 m;
    public up9 n;
    public up9 o;
    public int p;
    public up9 q;
    public up9 r;
    public int s;
    public int t;
    public int u;
    public up9 v;
    public p4e w;
    public boolean x;
    public up9 y;
    public int z;
    public int a = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int b = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int c = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int d = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int j = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public boolean k = true;
    public boolean l = true;

    public q4e() {
        uv4 uv4Var = r06.b;
        up9 up9Var = up9.e;
        this.m = up9Var;
        this.n = up9Var;
        this.o = up9Var;
        this.p = 0;
        this.q = up9Var;
        this.r = up9Var;
        this.s = 0;
        this.t = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.u = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.v = up9Var;
        this.w = p4e.d;
        this.x = false;
        this.y = up9Var;
        this.z = 0;
        this.A = true;
        this.B = up9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static up9 e(String[] strArr) {
        p06 p = r06.p();
        for (String str : strArr) {
            str.getClass();
            p.c(ufe.Y(str));
        }
        return p.g();
    }

    public void a(o4e o4eVar) {
        this.H.put(o4eVar.a, o4eVar);
    }

    public r4e b() {
        return new r4e(this);
    }

    public q4e c() {
        this.H.clear();
        return this;
    }

    public final void d(r4e r4eVar) {
        this.a = r4eVar.a;
        this.b = r4eVar.b;
        this.c = r4eVar.c;
        this.d = r4eVar.d;
        this.e = r4eVar.e;
        this.f = r4eVar.f;
        this.g = r4eVar.g;
        this.h = r4eVar.h;
        this.i = r4eVar.i;
        this.j = r4eVar.j;
        this.k = r4eVar.k;
        this.l = r4eVar.l;
        this.n = r4eVar.n;
        this.m = r4eVar.m;
        this.o = r4eVar.o;
        this.p = r4eVar.p;
        this.q = r4eVar.q;
        this.s = r4eVar.s;
        this.r = r4eVar.r;
        this.t = r4eVar.t;
        this.u = r4eVar.u;
        this.v = r4eVar.v;
        this.w = r4eVar.w;
        this.x = r4eVar.x;
        this.y = r4eVar.y;
        this.z = r4eVar.A;
        this.A = r4eVar.B;
        this.B = r4eVar.z;
        this.C = r4eVar.C;
        this.D = r4eVar.D;
        this.E = r4eVar.E;
        this.F = r4eVar.F;
        this.G = r4eVar.G;
        this.I = new HashSet(r4eVar.I);
        this.H = new HashMap(r4eVar.H);
    }
}
