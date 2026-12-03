// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class f22 implements t42 {
    public final /* synthetic */ x22 a;

    public f22(x22 x22Var) {
        this.a = x22Var;
    }

    @Override // t42
    public final void T() {
        this.a.J0(true);
    }

    @Override // t42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        x22 x22Var = this.a;
        t42 t42Var = x22Var.Y0;
        if (t42Var != null) {
            t42Var.l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        Object obj = x22Var.k1;
        if (obj instanceof t42) {
            ((t42) obj).l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        if (obj instanceof b68) {
            b68 b68Var = (b68) obj;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                cda cdaVar = new cda();
                cdaVar.c = (String) arrayList.get(i2);
                arrayList4.add(cdaVar);
            }
            b68Var.J1(arrayList4);
        }
    }

    @Override // t42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        x22 x22Var = this.a;
        t42 t42Var = x22Var.Y0;
        if (t42Var != null) {
            t42Var.n(arrayList, z, i, j);
            return;
        }
        e eVar = x22Var.k1;
        if (eVar instanceof cw1) {
            ((cw1) eVar).n(arrayList, z, i, j);
        } else if (eVar instanceof b68) {
            ((b68) eVar).J1(arrayList);
        }
    }

    @Override // t42
    public final void z() {
        x22 x22Var = this.a;
        t42 t42Var = x22Var.Y0;
        if (t42Var != null) {
            t42Var.z();
            return;
        }
        Object obj = x22Var.k1;
        if (obj instanceof t42) {
            ((t42) obj).z();
            return;
        }
        if (obj instanceof b68) {
            b68 b68Var = (b68) obj;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                b68Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
