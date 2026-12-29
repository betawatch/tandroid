// default package

import java.util.TreeMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ihb implements di6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ thb c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ uhb g;

    public ihb(uhb uhbVar, int i, String str, thb thbVar, String str2, int i2, String str3) {
        this.g = uhbVar;
        this.a = i;
        this.b = str;
        this.c = thbVar;
        this.d = str2;
        this.e = i2;
        this.f = str3;
    }

    @Override // di6
    public final void a(String str) {
        uhb uhbVar = this.g;
        if (this.a != uhbVar.P || uhbVar.i) {
            return;
        }
        uhbVar.Q = false;
        uhbVar.O = null;
        String str2 = this.b;
        String str3 = str == null ? str2 : mi6.g(str, false, null).text;
        if (str3 != null) {
            str2 = str3;
        }
        thb thbVar = this.c;
        thbVar.a.put(this.d, str2.replace('\n', ' ').trim());
        TreeMap treeMap = uhbVar.t;
        int i = this.e;
        khb khbVar = (khb) treeMap.get(Integer.valueOf(i));
        if (khbVar != null) {
            uhbVar.b(i, khbVar, thbVar);
        }
        if (this.f.equals(uhbVar.L)) {
            uhbVar.t();
        }
        uhbVar.r();
    }

    @Override // di6
    public final void b(String str) {
    }
}
