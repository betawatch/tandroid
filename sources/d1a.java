// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d1a implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ k1a b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ d1a(k1a k1aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = k1aVar;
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
        k1a k1aVar = this.b;
        switch (b) {
            case 0:
                int i = k1aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = pe4.C(((s87) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        s87 s87Var = new s87(i, ((s87) arrayList2.get(i2)).k, false, false);
                        s87Var.z0 = ((s87) arrayList2.get(i2)).z0;
                        s87Var.K5(k1aVar.L, true);
                        arrayList3.add(s87Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = pe4.C(((s87) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        s87 s87Var2 = new s87(i, ((s87) arrayList.get(i3)).k, false, false);
                        s87Var2.z0 = ((s87) arrayList.get(i3)).z0;
                        s87Var2.K5(k1aVar.L, true);
                        arrayList4.add(s87Var2);
                    }
                }
                ol.d3(new d1a(k1aVar, str, arrayList3, arrayList4));
                break;
            default:
                s8b s8bVar = k1aVar.a;
                if (str.equals(k1aVar.M)) {
                    if (k1aVar.r == 0) {
                        k1aVar.O.b(0);
                    }
                    k1aVar.e(arrayList2, arrayList, true);
                    if (k1aVar.r == 0) {
                        s8bVar.e(false, true);
                        ma6 ma6Var = s8bVar.e;
                        s8bVar.d.setText(of6.M0(2131745515, null));
                        ma6Var.setVisibility(0);
                        ma6Var.setText(of6.M0(2131745522, null));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ d1a(k1a k1aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = k1aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
