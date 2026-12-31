// default package

import java.util.TreeMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class eab implements pe6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ pab c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ qab g;

    public eab(qab qabVar, int i, String str, pab pabVar, String str2, int i2, String str3) {
        this.g = qabVar;
        this.a = i;
        this.b = str;
        this.c = pabVar;
        this.d = str2;
        this.e = i2;
        this.f = str3;
    }

    @Override // pe6
    public final void a(String str) {
        qab qabVar = this.g;
        if (this.a != qabVar.P || qabVar.i) {
            return;
        }
        qabVar.Q = false;
        qabVar.O = null;
        String str2 = this.b;
        String str3 = str == null ? str2 : ye6.g(str, false, null).text;
        if (str3 != null) {
            str2 = str3;
        }
        pab pabVar = this.c;
        pabVar.a.put(this.d, str2.replace('\n', ' ').trim());
        TreeMap treeMap = qabVar.t;
        int i = this.e;
        gab gabVar = (gab) treeMap.get(Integer.valueOf(i));
        if (gabVar != null) {
            qabVar.b(i, gabVar, pabVar);
        }
        if (this.f.equals(qabVar.L)) {
            qabVar.t();
        }
        qabVar.r();
    }

    @Override // pe6
    public final void b(String str) {
    }
}
