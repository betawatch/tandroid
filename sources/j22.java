// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class j22 implements ie8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ x22 d;

    public j22(x22 x22Var, HashMap hashMap, ArrayList arrayList) {
        this.d = x22Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // ie8
    public final boolean d() {
        return true;
    }

    @Override // ie8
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
                ((cw1) this.d.k1).v6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            cda cdaVar = new cda();
            arrayList.add(cdaVar);
            qs6 qs6Var = (qs6) obj;
            String str = qs6Var.h;
            if (str != null) {
                cdaVar.c = str;
            } else {
                cdaVar.l = qs6Var;
            }
            cdaVar.e = qs6Var.c;
            cdaVar.k = qs6Var.s;
            CharSequence charSequence = qs6Var.I;
            cdaVar.d = charSequence != null ? charSequence.toString() : null;
            cdaVar.i = qs6Var.n;
            cdaVar.j = qs6Var.r;
            cdaVar.h = qs6Var.x;
            TLRPC.BotInlineResult botInlineResult = qs6Var.N;
            if (botInlineResult != null && qs6Var.H) {
                cdaVar.m = botInlineResult;
                cdaVar.n = qs6Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // ie8
    public final void b() {
    }

    @Override // ie8
    public final void j(Editable editable) {
    }

    @Override // ie8
    public final void q() {
    }
}
