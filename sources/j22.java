// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        if (obj instanceof m88) {
            m88 m88Var = (m88) obj;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                m88Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                lf4.g(e, true);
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
        if (obj instanceof m88) {
            m88 m88Var = (m88) obj;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                hfa hfaVar = new hfa();
                hfaVar.c = (String) arrayList.get(i2);
                arrayList4.add(hfaVar);
            }
            m88Var.K1(arrayList4);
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
        if (eVar instanceof hw1) {
            ((hw1) eVar).n(arrayList, z, i, j);
        } else if (eVar instanceof m88) {
            ((m88) eVar).K1(arrayList);
        }
    }
}
