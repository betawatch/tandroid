// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ky9 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ ey9(ky9 ky9Var, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = ky9Var;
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
        ky9 ky9Var = this.b;
        switch (b) {
            case 0:
                int i = ky9Var.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = tc4.C(((y57) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        y57 y57Var = new y57(i, ((y57) arrayList2.get(i2)).k, false, false);
                        y57Var.z0 = ((y57) arrayList2.get(i2)).z0;
                        y57Var.J5(ky9Var.L, true);
                        arrayList3.add(y57Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = tc4.C(((y57) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        y57 y57Var2 = new y57(i, ((y57) arrayList.get(i3)).k, false, false);
                        y57Var2.z0 = ((y57) arrayList.get(i3)).z0;
                        y57Var2.J5(ky9Var.L, true);
                        arrayList4.add(y57Var2);
                    }
                }
                gl.d3(new ey9(ky9Var, str, arrayList3, arrayList4));
                break;
            default:
                o5b o5bVar = ky9Var.a;
                if (str.equals(ky9Var.M)) {
                    if (ky9Var.r == 0) {
                        ky9Var.O.b(0);
                    }
                    ky9Var.e(arrayList2, arrayList, true);
                    if (ky9Var.r == 0) {
                        o5bVar.e(false, true);
                        s76 s76Var = o5bVar.e;
                        o5bVar.d.setText(sc6.M0(2131745520, null));
                        s76Var.setVisibility(0);
                        s76Var.setText(sc6.M0(2131745527, null));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ey9(ky9 ky9Var, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = ky9Var;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
