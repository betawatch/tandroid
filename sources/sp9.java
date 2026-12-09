// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class sp9 {
    public final /* synthetic */ jq9 a;

    public sp9(jq9 jq9Var) {
        this.a = jq9Var;
    }

    public final void a(vl0 vl0Var) {
        jq9 jq9Var = this.a;
        ArrayList arrayList = jq9Var.u3;
        int indexOf = arrayList.indexOf(vl0Var);
        if (indexOf < 0 || !jq9.A3(vl0Var)) {
            return;
        }
        int T3 = jq9Var.T3(indexOf);
        if (T3 >= arrayList.size()) {
            T3 = arrayList.size() - 1;
        }
        wo9 wo9Var = jq9Var.S3;
        if (wo9Var != null) {
            wo9Var.d();
        }
        while (T3 >= indexOf) {
            arrayList.remove(T3);
            T3--;
        }
        vl0 vl0Var2 = null;
        vl0 vl0Var3 = indexOf > 0 ? (vl0) arrayList.get(indexOf - 1) : null;
        if (vl0Var3 != null && !vl0Var3.i && !jq9.A3(vl0Var3) && !jq9.H3(vl0Var3.b)) {
            vl0Var2 = vl0Var3;
        }
        if (arrayList.isEmpty()) {
            vl0Var2 = new vl0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(vl0Var2);
        }
        jq9Var.h3.O(false);
        wo9 wo9Var2 = jq9Var.S3;
        if (wo9Var2 != null) {
            wo9Var2.h();
        }
        if (vl0Var2 != null) {
            jq9Var.post(new dp9(jq9Var, vl0Var2, (byte) 23));
        }
    }
}
