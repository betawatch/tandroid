// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e42 implements zo8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ s42 d;

    public e42(s42 s42Var, HashMap hashMap, ArrayList arrayList) {
        this.d = s42Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // zo8
    public final void U(int i, boolean z, boolean z2) {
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
                ((qx1) this.d.n1).C6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            woa woaVar = new woa();
            arrayList.add(woaVar);
            j17 j17Var = (j17) obj;
            String str = j17Var.h;
            if (str != null) {
                woaVar.c = str;
            } else {
                woaVar.l = j17Var;
            }
            woaVar.e = j17Var.c;
            woaVar.k = j17Var.s;
            CharSequence charSequence = j17Var.I;
            woaVar.d = charSequence != null ? charSequence.toString() : null;
            woaVar.i = j17Var.n;
            woaVar.j = j17Var.r;
            woaVar.h = j17Var.x;
            TLRPC.BotInlineResult botInlineResult = j17Var.N;
            if (botInlineResult != null && j17Var.H) {
                woaVar.m = botInlineResult;
                woaVar.n = j17Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // zo8
    public final boolean g() {
        return true;
    }

    @Override // zo8
    public final void Q() {
    }

    @Override // zo8
    public final void u() {
    }

    @Override // zo8
    public final void x(Editable editable) {
    }
}
