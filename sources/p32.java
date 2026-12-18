// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p32 implements qo8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ d42 d;

    public p32(d42 d42Var, HashMap hashMap, ArrayList arrayList) {
        this.d = d42Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // qo8
    public final void N(int i, boolean z, boolean z2) {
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
                ((zw1) this.d.n1).B6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            moa moaVar = new moa();
            arrayList.add(moaVar);
            t07 t07Var = (t07) obj;
            String str = t07Var.h;
            if (str != null) {
                moaVar.c = str;
            } else {
                moaVar.l = t07Var;
            }
            moaVar.e = t07Var.c;
            moaVar.k = t07Var.s;
            CharSequence charSequence = t07Var.I;
            moaVar.d = charSequence != null ? charSequence.toString() : null;
            moaVar.i = t07Var.n;
            moaVar.j = t07Var.r;
            moaVar.h = t07Var.x;
            TLRPC.BotInlineResult botInlineResult = t07Var.N;
            if (botInlineResult != null && t07Var.H) {
                moaVar.m = botInlineResult;
                moaVar.n = t07Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // qo8
    public final boolean f() {
        return true;
    }

    @Override // qo8
    public final void J() {
    }

    @Override // qo8
    public final void q() {
    }

    @Override // qo8
    public final void t(Editable editable) {
    }
}
