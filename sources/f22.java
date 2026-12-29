// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f22 implements s42 {
    public final /* synthetic */ w22 a;

    public f22(w22 w22Var) {
        this.a = w22Var;
    }

    @Override // s42
    public final void E() {
        w22 w22Var = this.a;
        s42 s42Var = w22Var.b1;
        if (s42Var != null) {
            s42Var.E();
            return;
        }
        Object obj = w22Var.n1;
        if (obj instanceof s42) {
            ((s42) obj).E();
            return;
        }
        if (obj instanceof mb8) {
            mb8 mb8Var = (mb8) obj;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                mb8Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override // s42
    public final void a0() {
        this.a.J0(true);
    }

    @Override // s42
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        w22 w22Var = this.a;
        s42 s42Var = w22Var.b1;
        if (s42Var != null) {
            s42Var.m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        Object obj = w22Var.n1;
        if (obj instanceof s42) {
            ((s42) obj).m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        if (obj instanceof mb8) {
            mb8 mb8Var = (mb8) obj;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                nha nhaVar = new nha();
                nhaVar.c = (String) arrayList.get(i2);
                arrayList4.add(nhaVar);
            }
            mb8Var.R1(arrayList4);
        }
    }

    @Override // s42
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        w22 w22Var = this.a;
        s42 s42Var = w22Var.b1;
        if (s42Var != null) {
            s42Var.o(arrayList, z, i, j);
            return;
        }
        e eVar = w22Var.n1;
        if (eVar instanceof yv1) {
            ((yv1) eVar).o(arrayList, z, i, j);
        } else if (eVar instanceof mb8) {
            ((mb8) eVar).R1(arrayList);
        }
    }
}
