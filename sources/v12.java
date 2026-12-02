// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class v12 implements sd8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ j22 d;

    public v12(j22 j22Var, HashMap hashMap, ArrayList arrayList) {
        this.d = j22Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // sd8
    public final boolean d() {
        return true;
    }

    @Override // sd8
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
                ((ov1) this.d.k1).v6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            nca ncaVar = new nca();
            arrayList.add(ncaVar);
            vr6 vr6Var = (vr6) obj;
            String str = vr6Var.h;
            if (str != null) {
                ncaVar.c = str;
            } else {
                ncaVar.l = vr6Var;
            }
            ncaVar.e = vr6Var.c;
            ncaVar.k = vr6Var.s;
            CharSequence charSequence = vr6Var.I;
            ncaVar.d = charSequence != null ? charSequence.toString() : null;
            ncaVar.i = vr6Var.n;
            ncaVar.j = vr6Var.r;
            ncaVar.h = vr6Var.x;
            TLRPC.BotInlineResult botInlineResult = vr6Var.N;
            if (botInlineResult != null && vr6Var.H) {
                ncaVar.m = botInlineResult;
                ncaVar.n = vr6Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // sd8
    public final void b() {
    }

    @Override // sd8
    public final void o() {
    }

    @Override // sd8
    public final void h(Editable editable) {
    }
}
