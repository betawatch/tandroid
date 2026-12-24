// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class c22 implements r42 {
    public final /* synthetic */ u22 a;

    public c22(u22 u22Var) {
        this.a = u22Var;
    }

    @Override // r42
    public final void A() {
        u22 u22Var = this.a;
        r42 r42Var = u22Var.Y0;
        if (r42Var != null) {
            r42Var.A();
            return;
        }
        Object obj = u22Var.k1;
        if (obj instanceof r42) {
            ((r42) obj).A();
            return;
        }
        if (obj instanceof jb8) {
            jb8 jb8Var = (jb8) obj;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                jb8Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override // r42
    public final void S() {
        this.a.J0(true);
    }

    @Override // r42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        u22 u22Var = this.a;
        r42 r42Var = u22Var.Y0;
        if (r42Var != null) {
            r42Var.l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        Object obj = u22Var.k1;
        if (obj instanceof r42) {
            ((r42) obj).l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        if (obj instanceof jb8) {
            jb8 jb8Var = (jb8) obj;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                oia oiaVar = new oia();
                oiaVar.c = (String) arrayList.get(i2);
                arrayList4.add(oiaVar);
            }
            jb8Var.K1(arrayList4);
        }
    }

    @Override // r42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        u22 u22Var = this.a;
        r42 r42Var = u22Var.Y0;
        if (r42Var != null) {
            r42Var.n(arrayList, z, i, j);
            return;
        }
        e eVar = u22Var.k1;
        if (eVar instanceof zv1) {
            ((zv1) eVar).n(arrayList, z, i, j);
        } else if (eVar instanceof jb8) {
            ((jb8) eVar).K1(arrayList);
        }
    }
}
