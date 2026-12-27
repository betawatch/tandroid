// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rca implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ zca b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ rca(zca zcaVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = zcaVar;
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
        zca zcaVar = this.b;
        switch (b) {
            case 0:
                int i = zcaVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String D = gk4.D(((hh7) arrayList2.get(i2)).I0());
                    if (D != null && D.toLowerCase().contains(str)) {
                        hh7 hh7Var = new hh7(i, ((hh7) arrayList2.get(i2)).k, false, false);
                        hh7Var.z0 = ((hh7) arrayList2.get(i2)).z0;
                        hh7Var.Y5(zcaVar.O, true);
                        arrayList3.add(hh7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String D2 = gk4.D(((hh7) arrayList.get(i3)).I0());
                    if (D2 != null && D2.toLowerCase().contains(str)) {
                        hh7 hh7Var2 = new hh7(i, ((hh7) arrayList.get(i3)).k, false, false);
                        hh7Var2.z0 = ((hh7) arrayList.get(i3)).z0;
                        hh7Var2.Y5(zcaVar.O, true);
                        arrayList4.add(hh7Var2);
                    }
                }
                an.h3(new rca(zcaVar, str, arrayList3, arrayList4));
                break;
            default:
                ilb ilbVar = zcaVar.a;
                if (str.equals(zcaVar.P)) {
                    if (zcaVar.r == 0) {
                        zcaVar.R.b(0);
                    }
                    zcaVar.e(arrayList2, arrayList, true);
                    if (zcaVar.r == 0) {
                        ilbVar.e(false, true);
                        nj6 nj6Var = ilbVar.e;
                        ilbVar.d.setText(oo6.M0(2131745362, null));
                        nj6Var.setVisibility(0);
                        nj6Var.setText(oo6.M0(2131745369, null));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rca(zca zcaVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = zcaVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
