// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n0a implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ t0a b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ n0a(t0a t0aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = t0aVar;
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
        t0a t0aVar = this.b;
        switch (b) {
            case 0:
                int i = t0aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = vd4.C(((a87) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        a87 a87Var = new a87(i, ((a87) arrayList2.get(i2)).k, false, false);
                        a87Var.z0 = ((a87) arrayList2.get(i2)).z0;
                        a87Var.J5(t0aVar.L, true);
                        arrayList3.add(a87Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = vd4.C(((a87) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        a87 a87Var2 = new a87(i, ((a87) arrayList.get(i3)).k, false, false);
                        a87Var2.z0 = ((a87) arrayList.get(i3)).z0;
                        a87Var2.J5(t0aVar.L, true);
                        arrayList4.add(a87Var2);
                    }
                }
                gl.d3(new n0a(t0aVar, str, arrayList3, arrayList4));
                break;
            default:
                z7b z7bVar = t0aVar.a;
                if (str.equals(t0aVar.M)) {
                    if (t0aVar.r == 0) {
                        t0aVar.O.b(0);
                    }
                    t0aVar.e(arrayList2, arrayList, true);
                    if (t0aVar.r == 0) {
                        z7bVar.e(false, true);
                        t96 t96Var = z7bVar.e;
                        z7bVar.d.setText(ve6.M0(2131745520, null));
                        t96Var.setVisibility(0);
                        t96Var.setText(ve6.M0(2131745527, null));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ n0a(t0a t0aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = t0aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
