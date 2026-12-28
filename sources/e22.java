// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class e22 implements r42 {
    public final /* synthetic */ v22 a;

    public e22(v22 v22Var) {
        this.a = v22Var;
    }

    @Override // r42
    public final void E() {
        v22 v22Var = this.a;
        r42 r42Var = v22Var.b1;
        if (r42Var != null) {
            r42Var.E();
            return;
        }
        Object obj = v22Var.n1;
        if (obj instanceof r42) {
            ((r42) obj).E();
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
                tg4.g(e, true);
            }
        }
    }

    @Override // r42
    public final void Z() {
        this.a.J0(true);
    }

    @Override // r42
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        v22 v22Var = this.a;
        r42 r42Var = v22Var.b1;
        if (r42Var != null) {
            r42Var.m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        Object obj = v22Var.n1;
        if (obj instanceof r42) {
            ((r42) obj).m(arrayList, str, arrayList2, arrayList3, z, i, j, z2, j2);
            return;
        }
        if (obj instanceof u98) {
            u98 u98Var = (u98) obj;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ufa ufaVar = new ufa();
                ufaVar.c = (String) arrayList.get(i2);
                arrayList4.add(ufaVar);
            }
            u98Var.R1(arrayList4);
        }
    }

    @Override // r42
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        v22 v22Var = this.a;
        r42 r42Var = v22Var.b1;
        if (r42Var != null) {
            r42Var.o(arrayList, z, i, j);
            return;
        }
        e eVar = v22Var.n1;
        if (eVar instanceof yv1) {
            ((yv1) eVar).o(arrayList, z, i, j);
        } else if (eVar instanceof u98) {
            ((u98) eVar).R1(arrayList);
        }
    }
}
