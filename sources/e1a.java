// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e1a implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ l1a b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ e1a(l1a l1aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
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
                    String C = qe4.C(((t87) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        t87 t87Var = new t87(i, ((t87) arrayList2.get(i2)).k, false, false);
                        t87Var.z0 = ((t87) arrayList2.get(i2)).z0;
                        t87Var.K5(l1aVar.L, true);
                        arrayList3.add(t87Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = qe4.C(((t87) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        t87 t87Var2 = new t87(i, ((t87) arrayList.get(i3)).k, false, false);
                        t87Var2.z0 = ((t87) arrayList.get(i3)).z0;
                        t87Var2.K5(l1aVar.L, true);
                        arrayList4.add(t87Var2);
                    }
                }
                ol.d3(new e1a(l1aVar, str, arrayList3, arrayList4));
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
                        na6 na6Var = t8bVar.e;
                        t8bVar.d.setText(pf6.M0(2131745515, null));
                        na6Var.setVisibility(0);
                        na6Var.setText(pf6.M0(2131745522, null));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ e1a(l1a l1aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = l1aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
