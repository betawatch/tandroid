// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class i42 implements w62 {
    public final /* synthetic */ a52 a;

    public i42(a52 a52Var) {
        this.a = a52Var;
    }

    @Override // w62
    public final void E() {
        a52 a52Var = this.a;
        w62 w62Var = a52Var.b1;
        if (w62Var != null) {
            w62Var.E();
            return;
        }
        Object obj = a52Var.n1;
        if (obj instanceof w62) {
            ((w62) obj).E();
            return;
        }
        if (obj instanceof wh8) {
            wh8 wh8Var = (wh8) obj;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                wh8Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override // w62
    public final void Y() {
        this.a.J0(true);
    }

    @Override // w62
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        a52 a52Var = this.a;
        w62 w62Var = a52Var.b1;
        if (w62Var != null) {
            w62Var.m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        Object obj = a52Var.n1;
        if (obj instanceof w62) {
            ((w62) obj).m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        if (obj instanceof wh8) {
            wh8 wh8Var = (wh8) obj;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                dqa dqaVar = new dqa();
                dqaVar.c = (String) arrayList.get(i2);
                arrayList4.add(dqaVar);
            }
            wh8Var.R1(arrayList4);
        }
    }

    @Override // w62
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        a52 a52Var = this.a;
        w62 w62Var = a52Var.b1;
        if (w62Var != null) {
            w62Var.o(arrayList, z, i, j);
            return;
        }
        e eVar = a52Var.n1;
        if (eVar instanceof yx1) {
            ((yx1) eVar).o(arrayList, z, i, j);
        } else if (eVar instanceof wh8) {
            ((wh8) eVar).R1(arrayList);
        }
    }
}
