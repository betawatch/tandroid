// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class i22 implements qf8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ w22 d;

    public i22(w22 w22Var, HashMap hashMap, ArrayList arrayList) {
        this.d = w22Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // qf8
    public final boolean d() {
        return true;
    }

    @Override // qf8
    public final void r(int i, boolean z, boolean z2) {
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
                ((bw1) this.d.k1).v6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            jea jeaVar = new jea();
            arrayList.add(jeaVar);
            at6 at6Var = (at6) obj;
            String str = at6Var.h;
            if (str != null) {
                jeaVar.c = str;
            } else {
                jeaVar.l = at6Var;
            }
            jeaVar.e = at6Var.c;
            jeaVar.k = at6Var.s;
            CharSequence charSequence = at6Var.I;
            jeaVar.d = charSequence != null ? charSequence.toString() : null;
            jeaVar.i = at6Var.n;
            jeaVar.j = at6Var.r;
            jeaVar.h = at6Var.x;
            TLRPC.BotInlineResult botInlineResult = at6Var.N;
            if (botInlineResult != null && at6Var.H) {
                jeaVar.m = botInlineResult;
                jeaVar.n = at6Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // qf8
    public final void h() {
    }

    @Override // qf8
    public final void l(Editable editable) {
    }

    @Override // qf8
    public final void p() {
    }
}
