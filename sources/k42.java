// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k42 implements ep8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ y42 d;

    public k42(y42 y42Var, HashMap hashMap, ArrayList arrayList) {
        this.d = y42Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // ep8
    public final void L(int i, boolean z, boolean z2) {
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
                ((wx1) this.d.n1).B6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            dpa dpaVar = new dpa();
            arrayList.add(dpaVar);
            p17 p17Var = (p17) obj;
            String str = p17Var.h;
            if (str != null) {
                dpaVar.c = str;
            } else {
                dpaVar.l = p17Var;
            }
            dpaVar.e = p17Var.c;
            dpaVar.k = p17Var.s;
            CharSequence charSequence = p17Var.I;
            dpaVar.d = charSequence != null ? charSequence.toString() : null;
            dpaVar.i = p17Var.n;
            dpaVar.j = p17Var.r;
            dpaVar.h = p17Var.x;
            TLRPC.BotInlineResult botInlineResult = p17Var.N;
            if (botInlineResult != null && p17Var.H) {
                dpaVar.m = botInlineResult;
                dpaVar.n = p17Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // ep8
    public final boolean f() {
        return true;
    }

    @Override // ep8
    public final void I() {
    }

    @Override // ep8
    public final void n() {
    }

    @Override // ep8
    public final void s(Editable editable) {
    }
}
