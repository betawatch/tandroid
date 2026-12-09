// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r22 implements ch8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ f32 d;

    public r22(f32 f32Var, HashMap hashMap, ArrayList arrayList) {
        this.d = f32Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // ch8
    public final boolean e() {
        return true;
    }

    @Override // ch8
    public final void z(int i, boolean z, boolean z2) {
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
                ((kw1) this.d.k1).v6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            pfa pfaVar = new pfa();
            arrayList.add(pfaVar);
            lu6 lu6Var = (lu6) obj;
            String str = lu6Var.h;
            if (str != null) {
                pfaVar.c = str;
            } else {
                pfaVar.l = lu6Var;
            }
            pfaVar.e = lu6Var.c;
            pfaVar.k = lu6Var.s;
            CharSequence charSequence = lu6Var.I;
            pfaVar.d = charSequence != null ? charSequence.toString() : null;
            pfaVar.i = lu6Var.n;
            pfaVar.j = lu6Var.r;
            pfaVar.h = lu6Var.x;
            TLRPC.BotInlineResult botInlineResult = lu6Var.N;
            if (botInlineResult != null && lu6Var.H) {
                pfaVar.m = botInlineResult;
                pfaVar.n = lu6Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // ch8
    public final void g() {
    }

    @Override // ch8
    public final void k(Editable editable) {
    }

    @Override // ch8
    public final void v() {
    }
}
