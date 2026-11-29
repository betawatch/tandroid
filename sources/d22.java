// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d22 implements qb8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ o22 d;

    public d22(o22 o22Var, HashMap hashMap, ArrayList arrayList) {
        this.d = o22Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // qb8
    public final boolean f() {
        return true;
    }

    @Override // qb8
    public final void s(int i, boolean z, boolean z2) {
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
                ((zv1) this.d.Z1).v6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            iaa iaaVar = new iaa();
            arrayList.add(iaaVar);
            pq6 pq6Var = (pq6) obj;
            String str = pq6Var.h;
            if (str != null) {
                iaaVar.c = str;
            } else {
                iaaVar.l = pq6Var;
            }
            iaaVar.e = pq6Var.c;
            iaaVar.k = pq6Var.s;
            CharSequence charSequence = pq6Var.I;
            iaaVar.d = charSequence != null ? charSequence.toString() : null;
            iaaVar.i = pq6Var.n;
            iaaVar.j = pq6Var.r;
            iaaVar.h = pq6Var.x;
            TLRPC.BotInlineResult botInlineResult = pq6Var.N;
            if (botInlineResult != null && pq6Var.H) {
                iaaVar.m = botInlineResult;
                iaaVar.n = pq6Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // qb8
    public final void k() {
    }

    @Override // qb8
    public final void p() {
    }

    @Override // qb8
    public final void l(Editable editable) {
    }
}
