// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f1a implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ l1a b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ f1a(l1a l1aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = l1aVar;
        this.c = str;
        this.d = arrayList;
        this.e = arrayList2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.d;
        String str = this.c;
        l1a l1aVar = this.b;
        switch (b) {
            case 0:
                int i = l1aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = qe4.C(((u87) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        u87 u87Var = new u87(i, ((u87) arrayList2.get(i2)).k, false, false);
                        u87Var.z0 = ((u87) arrayList2.get(i2)).z0;
                        u87Var.L5(l1aVar.L, true);
                        arrayList3.add(u87Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = qe4.C(((u87) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        u87 u87Var2 = new u87(i, ((u87) arrayList.get(i3)).k, false, false);
                        u87Var2.z0 = ((u87) arrayList.get(i3)).z0;
                        u87Var2.L5(l1aVar.L, true);
                        arrayList4.add(u87Var2);
                    }
                }
                pl.e3(new f1a(l1aVar, str, arrayList3, arrayList4));
                break;
            default:
                t8b t8bVar = l1aVar.a;
                if (str.equals(l1aVar.M)) {
                    if (l1aVar.r == 0) {
                        l1aVar.O.b(0);
                    }
                    l1aVar.e(arrayList2, arrayList, true);
                    if (l1aVar.r == 0) {
                        t8bVar.e(false, true);
                        oa6 oa6Var = t8bVar.e;
                        t8bVar.d.setText(qf6.M0(2131745512, null));
                        oa6Var.setVisibility(0);
                        oa6Var.setText(qf6.M0(2131745519, null));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ f1a(l1a l1aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = l1aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
