// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class n22 implements ai8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ b32 d;

    public n22(b32 b32Var, HashMap hashMap, ArrayList arrayList) {
        this.d = b32Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // ai8
    public final boolean e() {
        return true;
    }

    @Override // ai8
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
            sga sgaVar = new sga();
            arrayList.add(sgaVar);
            av6 av6Var = (av6) obj;
            String str = av6Var.h;
            if (str != null) {
                sgaVar.c = str;
            } else {
                sgaVar.l = av6Var;
            }
            sgaVar.e = av6Var.c;
            sgaVar.k = av6Var.s;
            CharSequence charSequence = av6Var.I;
            sgaVar.d = charSequence != null ? charSequence.toString() : null;
            sgaVar.i = av6Var.n;
            sgaVar.j = av6Var.r;
            sgaVar.h = av6Var.x;
            TLRPC.BotInlineResult botInlineResult = av6Var.N;
            if (botInlineResult != null && av6Var.H) {
                sgaVar.m = botInlineResult;
                sgaVar.n = av6Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // ai8
    public final void h() {
    }

    @Override // ai8
    public final void i(Editable editable) {
    }

    @Override // ai8
    public final void j() {
    }
}
