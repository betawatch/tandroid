// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        if (obj instanceof z28) {
            z28 z28Var = (z28) obj;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                daa daaVar = new daa();
                daaVar.c = (String) arrayList.get(i2);
                arrayList4.add(daaVar);
            }
            z28Var.I1(arrayList4);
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
        } else if (eVar instanceof z28) {
            ((z28) eVar).I1(arrayList);
        }
    }

    @Override // p32
    public final void z() {
        s12 s12Var = this.a;
        p32 p32Var = s12Var.R1;
        if (p32Var != null) {
            p32Var.z();
            return;
        }
        Object obj = s12Var.Z1;
        if (obj instanceof p32) {
            ((p32) obj).z();
            return;
        }
        if (obj instanceof z28) {
            z28 z28Var = (z28) obj;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                z28Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }
}
