// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v12 implements rd8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ j22 d;

    public v12(j22 j22Var, HashMap hashMap, ArrayList arrayList) {
        this.d = j22Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // rd8
    public final boolean d() {
        return true;
    }

    @Override // rd8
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
                ((ov1) this.d.k1).u6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            mca mcaVar = new mca();
            arrayList.add(mcaVar);
            wr6 wr6Var = (wr6) obj;
            String str = wr6Var.h;
            if (str != null) {
                mcaVar.c = str;
            } else {
                mcaVar.l = wr6Var;
            }
            mcaVar.e = wr6Var.c;
            mcaVar.k = wr6Var.s;
            CharSequence charSequence = wr6Var.I;
            mcaVar.d = charSequence != null ? charSequence.toString() : null;
            mcaVar.i = wr6Var.n;
            mcaVar.j = wr6Var.r;
            mcaVar.h = wr6Var.x;
            TLRPC.BotInlineResult botInlineResult = wr6Var.N;
            if (botInlineResult != null && wr6Var.H) {
                mcaVar.m = botInlineResult;
                mcaVar.n = wr6Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // rd8
    public final void b() {
    }

    @Override // rd8
    public final void h(Editable editable) {
    }

    @Override // rd8
    public final void o() {
    }
}
