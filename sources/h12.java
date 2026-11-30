// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h12 implements oc8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ s12 d;

    public h12(s12 s12Var, HashMap hashMap, ArrayList arrayList) {
        this.d = s12Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // oc8
    public final boolean f() {
        return true;
    }

    @Override // oc8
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
                ((cv1) this.d.Z1).u6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            jba jbaVar = new jba();
            arrayList.add(jbaVar);
            yq6 yq6Var = (yq6) obj;
            String str = yq6Var.h;
            if (str != null) {
                jbaVar.c = str;
            } else {
                jbaVar.l = yq6Var;
            }
            jbaVar.e = yq6Var.c;
            jbaVar.k = yq6Var.s;
            CharSequence charSequence = yq6Var.I;
            jbaVar.d = charSequence != null ? charSequence.toString() : null;
            jbaVar.i = yq6Var.n;
            jbaVar.j = yq6Var.r;
            jbaVar.h = yq6Var.x;
            TLRPC.BotInlineResult botInlineResult = yq6Var.N;
            if (botInlineResult != null && yq6Var.H) {
                jbaVar.m = botInlineResult;
                jbaVar.n = yq6Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // oc8
    public final void k() {
    }

    @Override // oc8
    public final void l(Editable editable) {
    }

    @Override // oc8
    public final void p() {
    }
}
