// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c14 {
    public final vzc a;
    public final jpd b;
    public final uzc c;
    public final ArrayList d;
    public final dsb e;

    public c14(jpd jpdVar, ArrayList arrayList) {
        dsb dsbVar = null;
        this.a = null;
        this.b = jpdVar;
        this.c = jpdVar.set;
        this.d = arrayList;
        if (arrayList != null && !arrayList.isEmpty()) {
            dsbVar = (dsb) arrayList.get(0);
        }
        this.e = dsbVar;
    }

    public c14(vzc vzcVar, ArrayList arrayList) {
        this.a = vzcVar;
        this.b = null;
        this.c = vzcVar.set;
        this.d = arrayList;
        this.e = arrayList.isEmpty() ? null : (dsb) arrayList.get(0);
    }
}
