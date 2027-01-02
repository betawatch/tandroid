// default package

import java.util.HashSet;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class gbf implements qjf {
    public final /* synthetic */ fcf a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;
    public final /* synthetic */ xbf e;
    public final /* synthetic */ String f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ int h;
    public final /* synthetic */ yba i;
    public final /* synthetic */ n57 j;
    public final /* synthetic */ h1d k;
    public final /* synthetic */ String l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ HashSet n;
    public final /* synthetic */ Runnable[] o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ String q;
    public final /* synthetic */ ar6 r;
    public final /* synthetic */ long s;

    public /* synthetic */ gbf(fcf fcfVar, boolean[] zArr, boolean z, String str, xbf xbfVar, String str2, boolean z2, int i, yba ybaVar, n57 n57Var, h1d h1dVar, String str3, boolean z3, HashSet hashSet, Runnable[] runnableArr, boolean z4, String str4, ar6 ar6Var, long j) {
        this.a = fcfVar;
        this.b = zArr;
        this.c = z;
        this.d = str;
        this.e = xbfVar;
        this.f = str2;
        this.g = z2;
        this.h = i;
        this.i = ybaVar;
        this.j = n57Var;
        this.k = h1dVar;
        this.l = str3;
        this.m = z3;
        this.n = hashSet;
        this.o = runnableArr;
        this.p = z4;
        this.q = str4;
        this.r = ar6Var;
        this.s = j;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        final fcf fcfVar = this.a;
        final boolean[] zArr = this.b;
        boolean z = this.c;
        final String str = this.d;
        xbf xbfVar = this.e;
        final String str2 = this.f;
        final boolean z2 = this.g;
        int i = this.h;
        final yba ybaVar = this.i;
        final n57 n57Var = this.j;
        final h1d h1dVar = this.k;
        final String str3 = this.l;
        final boolean z3 = this.m;
        HashSet hashSet = this.n;
        final Runnable[] runnableArr = this.o;
        final boolean z4 = this.p;
        final String str4 = this.q;
        final ar6 ar6Var = this.r;
        long j = this.s;
        String str5 = (String) obj;
        Float f = (Float) obj2;
        if (zArr[0]) {
            return;
        }
        String i2 = LocalTranslate.i(str5);
        if (i2 != null ? i2.equals(str) || xc6.b(xc6.o(i2, str)) || xbfVar.a(i2) : !z) {
            str2 = i2;
        } else if (str2 == null || f.floatValue() >= 0.9f) {
            if (z || z2) {
                xbfVar.c.put(Integer.valueOf(i), i2);
            }
            ybaVar.run();
            return;
        }
        if (str2 == null || str2.equals(str)) {
            ybaVar.run();
            fcfVar.a(n57Var, z2, h1dVar, -1, str3, z3, false);
        } else {
            synchronized (fcfVar) {
                hashSet.add(Integer.valueOf(i));
            }
            jq7.f(fcfVar.currentAccount).k(jq7.P1, n57Var);
            LocalTranslate.d(str2, str, new Runnable() { // from class: lbf
                @Override // java.lang.Runnable
                public final void run() {
                    boolean[] zArr2 = zArr;
                    if (zArr2[0]) {
                        return;
                    }
                    runnableArr[0] = LocalTranslate.m(h1dVar, str2, str, false, new vbf(fcf.this, zArr2, z4, n57Var, str4, new int[]{-1, -1}, str3, z3, ybaVar, ar6Var, z2));
                }
            }, new sa7((Object) fcfVar, (Object) zArr, (Object) ybaVar, (Object) ar6Var, j, (byte) 22));
        }
    }
}
