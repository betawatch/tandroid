// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class n22 implements uh8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ b32 d;

    public n22(b32 b32Var, HashMap hashMap, ArrayList arrayList) {
        this.d = b32Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // uh8
    public final boolean e() {
        return true;
    }

    @Override // uh8
    public final void l(int i, boolean z, boolean z2) {
        if (z) {
            return;
        }
        HashMap hashMap = this.b;
        if (hashMap.isEmpty() || this.a) {
            return;
        }
        this.a = true;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.c;
            if (i2 >= arrayList2.size()) {
                ((gw1) this.d.k1).u6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            mga mgaVar = new mga();
            arrayList.add(mgaVar);
            uu6 uu6Var = (uu6) obj;
            String str = uu6Var.h;
            if (str != null) {
                mgaVar.c = str;
            } else {
                mgaVar.l = uu6Var;
            }
            mgaVar.e = uu6Var.c;
            mgaVar.k = uu6Var.s;
            CharSequence charSequence = uu6Var.I;
            mgaVar.d = charSequence != null ? charSequence.toString() : null;
            mgaVar.i = uu6Var.n;
            mgaVar.j = uu6Var.r;
            mgaVar.h = uu6Var.x;
            TLRPC.BotInlineResult botInlineResult = uu6Var.N;
            if (botInlineResult != null && uu6Var.H) {
                mgaVar.m = botInlineResult;
                mgaVar.n = uu6Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // uh8
    public final void h() {
    }

    @Override // uh8
    public final void i(Editable editable) {
    }

    @Override // uh8
    public final void j() {
    }
}
