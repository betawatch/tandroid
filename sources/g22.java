// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class g22 implements pj8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ u22 d;

    public g22(u22 u22Var, HashMap hashMap, ArrayList arrayList) {
        this.d = u22Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // pj8
    public final boolean d() {
        return true;
    }

    @Override // pj8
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
                ((zv1) this.d.k1).u6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            oia oiaVar = new oia();
            arrayList.add(oiaVar);
            bw6 bw6Var = (bw6) obj;
            String str = bw6Var.h;
            if (str != null) {
                oiaVar.c = str;
            } else {
                oiaVar.l = bw6Var;
            }
            oiaVar.e = bw6Var.c;
            oiaVar.k = bw6Var.s;
            CharSequence charSequence = bw6Var.I;
            oiaVar.d = charSequence != null ? charSequence.toString() : null;
            oiaVar.i = bw6Var.n;
            oiaVar.j = bw6Var.r;
            oiaVar.h = bw6Var.x;
            TLRPC.BotInlineResult botInlineResult = bw6Var.N;
            if (botInlineResult != null && bw6Var.H) {
                oiaVar.m = botInlineResult;
                oiaVar.n = bw6Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // pj8
    public final void h() {
    }

    @Override // pj8
    public final void m() {
    }

    @Override // pj8
    public final void k(Editable editable) {
    }
}
