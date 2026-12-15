// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u4a implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ a5a b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ u4a(a5a a5aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = a5aVar;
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
        a5a a5aVar = this.b;
        switch (b) {
            case 0:
                int i = a5aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = xf4.C(((db7) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        db7 db7Var = new db7(i, ((db7) arrayList2.get(i2)).k, false, false);
                        db7Var.z0 = ((db7) arrayList2.get(i2)).z0;
                        db7Var.O5(a5aVar.L, true);
                        arrayList3.add(db7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = xf4.C(((db7) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        db7 db7Var2 = new db7(i, ((db7) arrayList.get(i3)).k, false, false);
                        db7Var2.z0 = ((db7) arrayList.get(i3)).z0;
                        db7Var2.O5(a5aVar.L, true);
                        arrayList4.add(db7Var2);
                    }
                }
                bm.f3(new u4a(a5aVar, str, arrayList3, arrayList4));
                break;
            default:
                zcb zcbVar = a5aVar.a;
                if (str.equals(a5aVar.M)) {
                    if (a5aVar.r == 0) {
                        a5aVar.O.b(0);
                    }
                    a5aVar.e(arrayList2, arrayList, true);
                    if (a5aVar.r == 0) {
                        zcbVar.e(false, true);
                        id6 id6Var = zcbVar.e;
                        zcbVar.d.setText(ki6.M0(2131745440, null));
                        id6Var.setVisibility(0);
                        id6Var.setText(ki6.M0(2131745447, null));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ u4a(a5a a5aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = a5aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
