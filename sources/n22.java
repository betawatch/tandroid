// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class n22 implements tg8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ b32 d;

    public n22(b32 b32Var, HashMap hashMap, ArrayList arrayList) {
        this.d = b32Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // tg8
    public final boolean e() {
        return true;
    }

    @Override // tg8
    public final void q(int i, boolean z, boolean z2) {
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
                ((hw1) this.d.k1).w6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            hfa hfaVar = new hfa();
            arrayList.add(hfaVar);
            zt6 zt6Var = (zt6) obj;
            String str = zt6Var.h;
            if (str != null) {
                hfaVar.c = str;
            } else {
                hfaVar.l = zt6Var;
            }
            hfaVar.e = zt6Var.c;
            hfaVar.k = zt6Var.s;
            CharSequence charSequence = zt6Var.I;
            hfaVar.d = charSequence != null ? charSequence.toString() : null;
            hfaVar.i = zt6Var.n;
            hfaVar.j = zt6Var.r;
            hfaVar.h = zt6Var.x;
            TLRPC.BotInlineResult botInlineResult = zt6Var.N;
            if (botInlineResult != null && zt6Var.H) {
                hfaVar.m = botInlineResult;
                hfaVar.n = zt6Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // tg8
    public final void g() {
    }

    @Override // tg8
    public final void k(Editable editable) {
    }

    @Override // tg8
    public final void p() {
    }
}
