// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
        if (obj instanceof r78) {
            r78 r78Var = (r78) obj;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.setType("*/*");
                r78Var.startActivityForResult(intent, 21);
            } catch (Exception e) {
                if4.g(e, true);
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
        if (obj instanceof r78) {
            r78 r78Var = (r78) obj;
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                uea ueaVar = new uea();
                ueaVar.c = (String) arrayList.get(i2);
                arrayList4.add(ueaVar);
            }
            r78Var.J1(arrayList4);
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
        } else if (eVar instanceof r78) {
            ((r78) eVar).J1(arrayList);
        }
    }
}
