// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b42 implements p62 {
    public final /* synthetic */ t42 a;

    public b42(t42 t42Var) {
        this.a = t42Var;
    }

    @Override // p62
    public final void D() {
        t42 t42Var = this.a;
        p62 p62Var = t42Var.b1;
        if (p62Var != null) {
            p62Var.D();
            return;
        }
        Object obj = t42Var.n1;
        if (obj instanceof p62) {
            ((p62) obj).D();
            return;
        }
        if (obj instanceof rh8) {
            rh8 rh8Var = (rh8) obj;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                rh8Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    @Override // p62
    public final void Y() {
        this.a.J0(true);
    }

    @Override // p62
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        t42 t42Var = this.a;
        p62 p62Var = t42Var.b1;
        if (p62Var != null) {
            p62Var.m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        Object obj = t42Var.n1;
        if (obj instanceof p62) {
            ((p62) obj).m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        if (obj instanceof rh8) {
            rh8 rh8Var = (rh8) obj;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                vpa vpaVar = new vpa();
                vpaVar.c = (String) arrayList.get(i2);
                arrayList4.add(vpaVar);
            }
            rh8Var.R1(arrayList4);
        }
    }

    @Override // p62
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        t42 t42Var = this.a;
        p62 p62Var = t42Var.b1;
        if (p62Var != null) {
            p62Var.o(arrayList, z, i, j);
            return;
        }
        e eVar = t42Var.n1;
        if (eVar instanceof rx1) {
            ((rx1) eVar).o(arrayList, z, i, j);
        } else if (eVar instanceof rh8) {
            ((rh8) eVar).R1(arrayList);
        }
    }
}
