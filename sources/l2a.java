// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l2a implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ r2a b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ l2a(r2a r2aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = r2aVar;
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
        r2a r2aVar = this.b;
        switch (b) {
            case 0:
                int i = r2aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = ze4.C(((e97) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        e97 e97Var = new e97(i, ((e97) arrayList2.get(i2)).k, false, false);
                        e97Var.z0 = ((e97) arrayList2.get(i2)).z0;
                        e97Var.L5(r2aVar.L, true);
                        arrayList3.add(e97Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = ze4.C(((e97) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        e97 e97Var2 = new e97(i, ((e97) arrayList.get(i3)).k, false, false);
                        e97Var2.z0 = ((e97) arrayList.get(i3)).z0;
                        e97Var2.L5(r2aVar.L, true);
                        arrayList4.add(e97Var2);
                    }
                }
                pl.e3(new l2a(r2aVar, str, arrayList3, arrayList4));
                break;
            default:
                gab gabVar = r2aVar.a;
                if (str.equals(r2aVar.M)) {
                    if (r2aVar.r == 0) {
                        r2aVar.O.b(0);
                    }
                    r2aVar.e(arrayList2, arrayList, true);
                    if (r2aVar.r == 0) {
                        gabVar.e(false, true);
                        ya6 ya6Var = gabVar.e;
                        gabVar.d.setText(ag6.M0(2131745472, null));
                        ya6Var.setVisibility(0);
                        ya6Var.setText(ag6.M0(2131745479, null));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ l2a(r2a r2aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = r2aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
