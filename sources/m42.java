// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m42 implements eq8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ a52 d;

    public m42(a52 a52Var, HashMap hashMap, ArrayList arrayList) {
        this.d = a52Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // eq8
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
                ((yx1) this.d.n1).B6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            dqa dqaVar = new dqa();
            arrayList.add(dqaVar);
            e27 e27Var = (e27) obj;
            String str = e27Var.h;
            if (str != null) {
                dqaVar.c = str;
            } else {
                dqaVar.l = e27Var;
            }
            dqaVar.e = e27Var.c;
            dqaVar.k = e27Var.s;
            CharSequence charSequence = e27Var.I;
            dqaVar.d = charSequence != null ? charSequence.toString() : null;
            dqaVar.i = e27Var.n;
            dqaVar.j = e27Var.r;
            dqaVar.h = e27Var.x;
            TLRPC.BotInlineResult botInlineResult = e27Var.N;
            if (botInlineResult != null && e27Var.H) {
                dqaVar.m = botInlineResult;
                dqaVar.n = e27Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // eq8
    public final boolean f() {
        return true;
    }

    @Override // eq8
    public final void I() {
    }

    @Override // eq8
    public final void n() {
    }

    @Override // eq8
    public final void s(Editable editable) {
    }
}
