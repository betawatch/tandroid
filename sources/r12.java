// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class r12 implements f42 {
    public final /* synthetic */ j22 a;

    public r12(j22 j22Var) {
        this.a = j22Var;
    }

    @Override // f42
    public final void T() {
        this.a.J0(true);
    }

    @Override // f42
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        j22 j22Var = this.a;
        f42 f42Var = j22Var.Y0;
        if (f42Var != null) {
            f42Var.k(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        Object obj = j22Var.k1;
        if (obj instanceof f42) {
            ((f42) obj).k(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        if (obj instanceof l58) {
            l58 l58Var = (l58) obj;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                nca ncaVar = new nca();
                ncaVar.c = (String) arrayList.get(i2);
                arrayList4.add(ncaVar);
            }
            l58Var.J1(arrayList4);
        }
    }

    @Override // f42
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
        j22 j22Var = this.a;
        f42 f42Var = j22Var.Y0;
        if (f42Var != null) {
            f42Var.m(arrayList, z, i, j);
            return;
        }
        e eVar = j22Var.k1;
        if (eVar instanceof ov1) {
            ((ov1) eVar).m(arrayList, z, i, j);
        } else if (eVar instanceof l58) {
            ((l58) eVar).J1(arrayList);
        }
    }

    @Override // f42
    public final void z() {
        j22 j22Var = this.a;
        f42 f42Var = j22Var.Y0;
        if (f42Var != null) {
            f42Var.z();
            return;
        }
        Object obj = j22Var.k1;
        if (obj instanceof f42) {
            ((f42) obj).z();
            return;
        }
        if (obj instanceof l58) {
            l58 l58Var = (l58) obj;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                l58Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }
}
