// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l32 implements z52 {
    public final /* synthetic */ d42 a;

    public l32(d42 d42Var) {
        this.a = d42Var;
    }

    @Override // z52
    public final void D() {
        d42 d42Var = this.a;
        z52 z52Var = d42Var.b1;
        if (z52Var != null) {
            z52Var.D();
            return;
        }
        Object obj = d42Var.n1;
        if (obj instanceof z52) {
            ((z52) obj).D();
            return;
        }
        if (obj instanceof lg8) {
            lg8 lg8Var = (lg8) obj;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                lg8Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override // z52
    public final void Y() {
        this.a.J0(true);
    }

    @Override // z52
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        d42 d42Var = this.a;
        z52 z52Var = d42Var.b1;
        if (z52Var != null) {
            z52Var.m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        Object obj = d42Var.n1;
        if (obj instanceof z52) {
            ((z52) obj).m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        if (obj instanceof lg8) {
            lg8 lg8Var = (lg8) obj;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                moa moaVar = new moa();
                moaVar.c = (String) arrayList.get(i2);
                arrayList4.add(moaVar);
            }
            lg8Var.R1(arrayList4);
        }
    }

    @Override // z52
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        d42 d42Var = this.a;
        z52 z52Var = d42Var.b1;
        if (z52Var != null) {
            z52Var.o(arrayList, z, i, j);
            return;
        }
        e eVar = d42Var.n1;
        if (eVar instanceof zw1) {
            ((zw1) eVar).o(arrayList, z, i, j);
        } else if (eVar instanceof lg8) {
            ((lg8) eVar).R1(arrayList);
        }
    }
}
