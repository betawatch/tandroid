// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j22 implements x42 {
    public final /* synthetic */ b32 a;

    public j22(b32 b32Var) {
        this.a = b32Var;
    }

    @Override // x42
    public final void A() {
        b32 b32Var = this.a;
        x42 x42Var = b32Var.Y0;
        if (x42Var != null) {
            x42Var.A();
            return;
        }
        Object obj = b32Var.k1;
        if (obj instanceof x42) {
            ((x42) obj).A();
            return;
        }
        if (obj instanceof u98) {
            u98 u98Var = (u98) obj;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                u98Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override // x42
    public final void T() {
        this.a.J0(true);
    }

    @Override // x42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        b32 b32Var = this.a;
        x42 x42Var = b32Var.Y0;
        if (x42Var != null) {
            x42Var.l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        Object obj = b32Var.k1;
        if (obj instanceof x42) {
            ((x42) obj).l(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        if (obj instanceof u98) {
            u98 u98Var = (u98) obj;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                sga sgaVar = new sga();
                sgaVar.c = (String) arrayList.get(i2);
                arrayList4.add(sgaVar);
            }
            u98Var.K1(arrayList4);
        }
    }

    @Override // x42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        b32 b32Var = this.a;
        x42 x42Var = b32Var.Y0;
        if (x42Var != null) {
            x42Var.n(arrayList, z, i, j);
            return;
        }
        e eVar = b32Var.k1;
        if (eVar instanceof gw1) {
            ((gw1) eVar).n(arrayList, z, i, j);
        } else if (eVar instanceof u98) {
            ((u98) eVar).K1(arrayList);
        }
    }
}
