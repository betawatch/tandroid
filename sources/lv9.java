// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ rv9 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ lv9(rv9 rv9Var, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = rv9Var;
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
        rv9 rv9Var = this.b;
        switch (b) {
            case 0:
                int i = rv9Var.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String D = sc4.D(((n57) arrayList2.get(i2)).I0());
                    if (D != null && D.toLowerCase().contains(str)) {
                        n57 n57Var = new n57(i, ((n57) arrayList2.get(i2)).k, false, false);
                        n57Var.z0 = ((n57) arrayList2.get(i2)).z0;
                        n57Var.a6(rv9Var.O, true);
                        arrayList3.add(n57Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String D2 = sc4.D(((n57) arrayList.get(i3)).I0());
                    if (D2 != null && D2.toLowerCase().contains(str)) {
                        n57 n57Var2 = new n57(i, ((n57) arrayList.get(i3)).k, false, false);
                        n57Var2.z0 = ((n57) arrayList.get(i3)).z0;
                        n57Var2.a6(rv9Var.O, true);
                        arrayList4.add(n57Var2);
                    }
                }
                pm.h3(new lv9(rv9Var, str, arrayList3, arrayList4));
                break;
            default:
                r0b r0bVar = rv9Var.a;
                if (str.equals(rv9Var.P)) {
                    if (rv9Var.r == 0) {
                        rv9Var.R.b(0);
                    }
                    rv9Var.e(arrayList2, arrayList, true);
                    if (rv9Var.r == 0) {
                        r0bVar.e(false, true);
                        x76 x76Var = r0bVar.e;
                        r0bVar.d.setText(md6.M0(2131745329, null));
                        x76Var.setVisibility(0);
                        x76Var.setText(md6.M0(2131745336, null));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ lv9(rv9 rv9Var, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = rv9Var;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
