// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class n22 implements yh8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ b32 d;

    public n22(b32 b32Var, HashMap hashMap, ArrayList arrayList) {
        this.d = b32Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // yh8
    public final boolean e() {
        return true;
    }

    @Override // yh8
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
            qga qgaVar = new qga();
            arrayList.add(qgaVar);
            yu6 yu6Var = (yu6) obj;
            String str = yu6Var.h;
            if (str != null) {
                qgaVar.c = str;
            } else {
                qgaVar.l = yu6Var;
            }
            qgaVar.e = yu6Var.c;
            qgaVar.k = yu6Var.s;
            CharSequence charSequence = yu6Var.I;
            qgaVar.d = charSequence != null ? charSequence.toString() : null;
            qgaVar.i = yu6Var.n;
            qgaVar.j = yu6Var.r;
            qgaVar.h = yu6Var.x;
            TLRPC.BotInlineResult botInlineResult = yu6Var.N;
            if (botInlineResult != null && yu6Var.H) {
                qgaVar.m = botInlineResult;
                qgaVar.n = yu6Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // yh8
    public final void h() {
    }

    @Override // yh8
    public final void i(Editable editable) {
    }

    @Override // yh8
    public final void j() {
    }
}
