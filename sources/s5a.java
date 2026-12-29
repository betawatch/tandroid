// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class s5a implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ z5a b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ s5a(z5a z5aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = z5aVar;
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
        z5a z5aVar = this.b;
        switch (b) {
            case 0:
                int i = z5aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String D = pg4.D(((dc7) arrayList2.get(i2)).I0());
                    if (D != null && D.toLowerCase().contains(str)) {
                        dc7 dc7Var = new dc7(i, ((dc7) arrayList2.get(i2)).k, false, false);
                        dc7Var.z0 = ((dc7) arrayList2.get(i2)).z0;
                        dc7Var.a6(z5aVar.O, true);
                        arrayList3.add(dc7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String D2 = pg4.D(((dc7) arrayList.get(i3)).I0());
                    if (D2 != null && D2.toLowerCase().contains(str)) {
                        dc7 dc7Var2 = new dc7(i, ((dc7) arrayList.get(i3)).k, false, false);
                        dc7Var2.z0 = ((dc7) arrayList.get(i3)).z0;
                        dc7Var2.a6(z5aVar.O, true);
                        arrayList4.add(dc7Var2);
                    }
                }
                nm.h3(new s5a(z5aVar, str, arrayList3, arrayList4));
                break;
            default:
                scb scbVar = z5aVar.a;
                if (str.equals(z5aVar.P)) {
                    if (z5aVar.r == 0) {
                        z5aVar.R.b(0);
                    }
                    z5aVar.e(arrayList2, arrayList, true);
                    if (z5aVar.r == 0) {
                        scbVar.e(false, true);
                        od6 od6Var = scbVar.e;
                        scbVar.d.setText(fj6.M0(2131745329, null));
                        od6Var.setVisibility(0);
                        od6Var.setText(fj6.M0(2131745336, null));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ s5a(z5a z5aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = z5aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
