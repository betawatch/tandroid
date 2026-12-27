// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a42 implements o62 {
    public final /* synthetic */ s42 a;

    public a42(s42 s42Var) {
        this.a = s42Var;
    }

    @Override // o62
    public final void D() {
        s42 s42Var = this.a;
        o62 o62Var = s42Var.b1;
        if (o62Var != null) {
            o62Var.D();
            return;
        }
        Object obj = s42Var.n1;
        if (obj instanceof o62) {
            ((o62) obj).D();
            return;
        }
        if (obj instanceof rg8) {
            rg8 rg8Var = (rg8) obj;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                rg8Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    @Override // o62
    public final void Y() {
        this.a.J0(true);
    }

    @Override // o62
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        s42 s42Var = this.a;
        o62 o62Var = s42Var.b1;
        if (o62Var != null) {
            o62Var.m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        Object obj = s42Var.n1;
        if (obj instanceof o62) {
            ((o62) obj).m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        if (obj instanceof rg8) {
            rg8 rg8Var = (rg8) obj;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                woa woaVar = new woa();
                woaVar.c = (String) arrayList.get(i2);
                arrayList4.add(woaVar);
            }
            rg8Var.R1(arrayList4);
        }
    }

    @Override // o62
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        s42 s42Var = this.a;
        o62 o62Var = s42Var.b1;
        if (o62Var != null) {
            o62Var.o(arrayList, z, i, j);
            return;
        }
        e eVar = s42Var.n1;
        if (eVar instanceof qx1) {
            ((qx1) eVar).o(arrayList, z, i, j);
        } else if (eVar instanceof rg8) {
            ((rg8) eVar).R1(arrayList);
        }
    }
}
