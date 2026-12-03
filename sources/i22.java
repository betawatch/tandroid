// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class i22 implements he8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ w22 d;

    public i22(w22 w22Var, HashMap hashMap, ArrayList arrayList) {
        this.d = w22Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // he8
    public final boolean d() {
        return true;
    }

    @Override // he8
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
                ((bw1) this.d.k1).v6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            bda bdaVar = new bda();
            arrayList.add(bdaVar);
            os6 os6Var = (os6) obj;
            String str = os6Var.h;
            if (str != null) {
                bdaVar.c = str;
            } else {
                bdaVar.l = os6Var;
            }
            bdaVar.e = os6Var.c;
            bdaVar.k = os6Var.s;
            CharSequence charSequence = os6Var.I;
            bdaVar.d = charSequence != null ? charSequence.toString() : null;
            bdaVar.i = os6Var.n;
            bdaVar.j = os6Var.r;
            bdaVar.h = os6Var.x;
            TLRPC.BotInlineResult botInlineResult = os6Var.N;
            if (botInlineResult != null && os6Var.H) {
                bdaVar.m = botInlineResult;
                bdaVar.n = os6Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // he8
    public final void b() {
    }

    @Override // he8
    public final void j(Editable editable) {
    }

    @Override // he8
    public final void q() {
    }
}
