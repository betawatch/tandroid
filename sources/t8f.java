// default package

import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class t8f {
    public boolean A;
    public da9 B;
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
    public da9 m;
    public da9 n;
    public da9 o;
    public int p;
    public da9 q;
    public da9 r;
    public int s;
    public int t;
    public int u;
    public da9 v;
    public s8f w;
    public boolean x;
    public da9 y;
    public int z;
    public int a = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int b = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int c = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int d = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int j = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public boolean k = true;
    public boolean l = true;

    public t8f() {
        sn4 sn4Var = xp5.b;
        da9 da9Var = da9.e;
        this.m = da9Var;
        this.n = da9Var;
        this.o = da9Var;
        this.p = 0;
        this.q = da9Var;
        this.r = da9Var;
        this.s = 0;
        this.t = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.u = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.v = da9Var;
        this.w = s8f.d;
        this.x = false;
        this.y = da9Var;
        this.z = 0;
        this.A = true;
        this.B = da9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static da9 e(String[] strArr) {
        vp5 p = xp5.p();
        for (String str : strArr) {
            str.getClass();
            p.c(ojf.Y(str));
        }
        return p.g();
    }

    public void a(r8f r8fVar) {
        this.H.put(r8fVar.a, r8fVar);
    }

    public u8f b() {
        return new u8f(this);
    }

    public t8f c() {
        this.H.clear();
        return this;
    }

    public final void d(u8f u8fVar) {
        this.a = u8fVar.a;
        this.b = u8fVar.b;
        this.c = u8fVar.c;
        this.d = u8fVar.d;
        this.e = u8fVar.e;
        this.f = u8fVar.f;
        this.g = u8fVar.g;
        this.h = u8fVar.h;
        this.i = u8fVar.i;
        this.j = u8fVar.j;
        this.k = u8fVar.k;
        this.l = u8fVar.l;
        this.n = u8fVar.n;
        this.m = u8fVar.m;
        this.o = u8fVar.o;
        this.p = u8fVar.p;
        this.q = u8fVar.q;
        this.s = u8fVar.s;
        this.r = u8fVar.r;
        this.t = u8fVar.t;
        this.u = u8fVar.u;
        this.v = u8fVar.v;
        this.w = u8fVar.w;
        this.x = u8fVar.x;
        this.y = u8fVar.y;
        this.z = u8fVar.A;
        this.A = u8fVar.B;
        this.B = u8fVar.z;
        this.C = u8fVar.C;
        this.D = u8fVar.D;
        this.E = u8fVar.E;
        this.F = u8fVar.F;
        this.G = u8fVar.G;
        this.I = new HashSet(u8fVar.I);
        this.H = new HashMap(u8fVar.H);
    }
}
