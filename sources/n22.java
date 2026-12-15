// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class n22 implements xh8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ b32 d;

    public n22(b32 b32Var, HashMap hashMap, ArrayList arrayList) {
        this.d = b32Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // xh8
    public final boolean e() {
        return true;
    }

    @Override // xh8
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
            pga pgaVar = new pga();
            arrayList.add(pgaVar);
            xu6 xu6Var = (xu6) obj;
            String str = xu6Var.h;
            if (str != null) {
                pgaVar.c = str;
            } else {
                pgaVar.l = xu6Var;
            }
            pgaVar.e = xu6Var.c;
            pgaVar.k = xu6Var.s;
            CharSequence charSequence = xu6Var.I;
            pgaVar.d = charSequence != null ? charSequence.toString() : null;
            pgaVar.i = xu6Var.n;
            pgaVar.j = xu6Var.r;
            pgaVar.h = xu6Var.x;
            TLRPC.BotInlineResult botInlineResult = xu6Var.N;
            if (botInlineResult != null && xu6Var.H) {
                pgaVar.m = botInlineResult;
                pgaVar.n = xu6Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // xh8
    public final void h() {
    }

    @Override // xh8
    public final void i(Editable editable) {
    }

    @Override // xh8
    public final void j() {
    }
}
