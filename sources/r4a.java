// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r4a implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ x4a b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;

    public /* synthetic */ r4a(x4a x4aVar, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.b = x4aVar;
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
        x4a x4aVar = this.b;
        switch (b) {
            case 0:
                int i = x4aVar.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    String C = wf4.C(((ab7) arrayList2.get(i2)).F0());
                    if (C != null && C.toLowerCase().contains(str)) {
                        ab7 ab7Var = new ab7(i, ((ab7) arrayList2.get(i2)).k, false, false);
                        ab7Var.z0 = ((ab7) arrayList2.get(i2)).z0;
                        ab7Var.O5(x4aVar.L, true);
                        arrayList3.add(ab7Var);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String C2 = wf4.C(((ab7) arrayList.get(i3)).F0());
                    if (C2 != null && C2.toLowerCase().contains(str)) {
                        ab7 ab7Var2 = new ab7(i, ((ab7) arrayList.get(i3)).k, false, false);
                        ab7Var2.z0 = ((ab7) arrayList.get(i3)).z0;
                        ab7Var2.O5(x4aVar.L, true);
                        arrayList4.add(ab7Var2);
                    }
                }
                bm.f3(new r4a(x4aVar, str, arrayList3, arrayList4));
                break;
            default:
                wcb wcbVar = x4aVar.a;
                if (str.equals(x4aVar.M)) {
                    if (x4aVar.r == 0) {
                        x4aVar.O.b(0);
                    }
                    x4aVar.e(arrayList2, arrayList, true);
                    if (x4aVar.r == 0) {
                        wcbVar.e(false, true);
                        fd6 fd6Var = wcbVar.e;
                        wcbVar.d.setText(hi6.M0(2131745440, null));
                        fd6Var.setVisibility(0);
                        fd6Var.setText(hi6.M0(2131745447, null));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ r4a(x4a x4aVar, ArrayList arrayList, String str, ArrayList arrayList2) {
        this.b = x4aVar;
        this.d = arrayList;
        this.c = str;
        this.e = arrayList2;
    }
}
