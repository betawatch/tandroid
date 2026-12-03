// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e22 implements s42 {
    public final /* synthetic */ w22 a;

    public e22(w22 w22Var) {
        this.a = w22Var;
    }

    @Override // s42
    public final void T() {
        this.a.J0(true);
    }

    @Override // s42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        w22 w22Var = this.a;
        s42 s42Var = w22Var.Y0;
        if (s42Var != null) {
            s42Var.l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        Object obj = w22Var.k1;
        if (obj instanceof s42) {
            ((s42) obj).l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        if (obj instanceof a68) {
            a68 a68Var = (a68) obj;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                bda bdaVar = new bda();
                bdaVar.c = (String) arrayList.get(i2);
                arrayList4.add(bdaVar);
            }
            a68Var.J1(arrayList4);
        }
    }

    @Override // s42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        w22 w22Var = this.a;
        s42 s42Var = w22Var.Y0;
        if (s42Var != null) {
            s42Var.n(arrayList, z, i, j);
            return;
        }
        e eVar = w22Var.k1;
        if (eVar instanceof bw1) {
            ((bw1) eVar).n(arrayList, z, i, j);
        } else if (eVar instanceof a68) {
            ((a68) eVar).J1(arrayList);
        }
    }

    @Override // s42
    public final void z() {
        w22 w22Var = this.a;
        s42 s42Var = w22Var.Y0;
        if (s42Var != null) {
            s42Var.z();
            return;
        }
        Object obj = w22Var.k1;
        if (obj instanceof s42) {
            ((s42) obj).z();
            return;
        }
        if (obj instanceof a68) {
            a68 a68Var = (a68) obj;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                a68Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }
}
