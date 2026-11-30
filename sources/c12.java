// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c12 implements p32 {
    public final /* synthetic */ s12 a;

    public c12(s12 s12Var) {
        this.a = s12Var;
    }

    @Override // p32
    public final void R() {
        this.a.l1(true);
    }

    @Override // p32
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        s12 s12Var = this.a;
        p32 p32Var = s12Var.R1;
        if (p32Var != null) {
            p32Var.k(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        Object obj = s12Var.Z1;
        if (obj instanceof p32) {
            ((p32) obj).k(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        if (obj instanceof g48) {
            g48 g48Var = (g48) obj;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                jba jbaVar = new jba();
                jbaVar.c = (String) arrayList.get(i2);
                arrayList4.add(jbaVar);
            }
            g48Var.I1(arrayList4);
        }
    }

    @Override // p32
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
        s12 s12Var = this.a;
        p32 p32Var = s12Var.R1;
        if (p32Var != null) {
            p32Var.m(arrayList, z, i, j);
            return;
        }
        e eVar = s12Var.Z1;
        if (eVar instanceof cv1) {
            ((cv1) eVar).m(arrayList, z, i, j);
        } else if (eVar instanceof g48) {
            ((g48) eVar).I1(arrayList);
        }
    }

    @Override // p32
    public final void y() {
        s12 s12Var = this.a;
        p32 p32Var = s12Var.R1;
        if (p32Var != null) {
            p32Var.y();
            return;
        }
        Object obj = s12Var.Z1;
        if (obj instanceof p32) {
            ((p32) obj).y();
            return;
        }
        if (obj instanceof g48) {
            g48 g48Var = (g48) obj;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                g48Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }
}
