// default package

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class fbf implements rjf {
    public final /* synthetic */ ecf a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;
    public final /* synthetic */ wbf e;
    public final /* synthetic */ String f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ int h;
    public final /* synthetic */ mga i;
    public final /* synthetic */ z77 j;
    public final /* synthetic */ TLRPC.TL_textWithEntities k;
    public final /* synthetic */ String l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ HashSet n;
    public final /* synthetic */ Runnable[] o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ String q;
    public final /* synthetic */ ft6 r;
    public final /* synthetic */ long s;

    public /* synthetic */ fbf(ecf ecfVar, boolean[] zArr, boolean z, String str, wbf wbfVar, String str2, boolean z2, int i, mga mgaVar, z77 z77Var, TLRPC.TL_textWithEntities tL_textWithEntities, String str3, boolean z3, HashSet hashSet, Runnable[] runnableArr, boolean z4, String str4, ft6 ft6Var, long j) {
        this.a = ecfVar;
        this.b = zArr;
        this.c = z;
        this.d = str;
        this.e = wbfVar;
        this.f = str2;
        this.g = z2;
        this.h = i;
        this.i = mgaVar;
        this.j = z77Var;
        this.k = tL_textWithEntities;
        this.l = str3;
        this.m = z3;
        this.n = hashSet;
        this.o = runnableArr;
        this.p = z4;
        this.q = str4;
        this.r = ft6Var;
        this.s = j;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        final ecf ecfVar = this.a;
        final boolean[] zArr = this.b;
        boolean z = this.c;
        final String str = this.d;
        wbf wbfVar = this.e;
        final String str2 = this.f;
        final boolean z2 = this.g;
        int i = this.h;
        final mga mgaVar = this.i;
        final z77 z77Var = this.j;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.k;
        final String str3 = this.l;
        final boolean z3 = this.m;
        HashSet hashSet = this.n;
        final Runnable[] runnableArr = this.o;
        final boolean z4 = this.p;
        final String str4 = this.q;
        final ft6 ft6Var = this.r;
        long j = this.s;
        String str5 = (String) obj;
        Float f = (Float) obj2;
        if (zArr[0]) {
            return;
        }
        String i2 = LocalTranslate.i(str5);
        if (i2 != null ? i2.equals(str) || cf6.b(cf6.o(i2, str)) || wbfVar.a(i2) : !z) {
            str2 = i2;
        } else if (str2 == null || f.floatValue() >= 0.9f) {
            if (z || z2) {
                wbfVar.c.put(Integer.valueOf(i), i2);
            }
            mgaVar.run();
            return;
        }
        if (str2 == null || str2.equals(str)) {
            mgaVar.run();
            ecfVar.a(z77Var, z2, tL_textWithEntities, -1, str3, z3, false);
        } else {
            synchronized (ecfVar) {
                hashSet.add(Integer.valueOf(i));
            }
            ws7.f(ecfVar.currentAccount).k(ws7.P1, z77Var);
            LocalTranslate.d(str2, str, new Runnable() { // from class: mbf
                @Override // java.lang.Runnable
                public final void run() {
                    boolean[] zArr2 = zArr;
                    if (zArr2[0]) {
                        return;
                    }
                    runnableArr[0] = LocalTranslate.m(tL_textWithEntities, str2, str, false, new ubf(ecf.this, zArr2, z4, z77Var, str4, new int[]{-1, -1}, str3, z3, mgaVar, ft6Var, z2));
                }
            }, new fd7((Object) ecfVar, (Object) zArr, (Object) mgaVar, (Object) ft6Var, j, (byte) 22));
        }
    }
}
