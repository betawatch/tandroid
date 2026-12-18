// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kca implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ rca b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ kca(rca rcaVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = rcaVar;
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
        rca rcaVar = this.b;
        switch (b) {
            case 0:
                int i = rcaVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = kj4.C(((ug7) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        ug7 ug7Var = new ug7(i, ((ug7) arrayList2.get(i2)).k, false, false);
                        ug7Var.z0 = ((ug7) arrayList2.get(i2)).z0;
                        ug7Var.R5(rcaVar.O, true);
                        arrayList3.add(ug7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = kj4.C(((ug7) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        ug7 ug7Var2 = new ug7(i, ((ug7) arrayList.get(i3)).k, false, false);
                        ug7Var2.z0 = ((ug7) arrayList.get(i3)).z0;
                        ug7Var2.R5(rcaVar.O, true);
                        arrayList4.add(ug7Var2);
                    }
                }
                cm.f3(new kca(rcaVar, str, arrayList3, arrayList4));
                break;
            default:
                rkb rkbVar = rcaVar.a;
                if (str.equals(rcaVar.P)) {
                    if (rcaVar.r == 0) {
                        rcaVar.R.b(0);
                    }
                    rcaVar.e(arrayList2, arrayList, true);
                    if (rcaVar.r == 0) {
                        rkbVar.e(false, true);
                        mi6 mi6Var = rkbVar.e;
                        rkbVar.d.setText(on6.M0(2131745404, null));
                        mi6Var.setVisibility(0);
                        mi6Var.setText(on6.M0(2131745411, null));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ kca(rca rcaVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = rcaVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
