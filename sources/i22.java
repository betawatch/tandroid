// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class i22 implements ie8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ w22 d;

    public i22(w22 w22Var, HashMap hashMap, ArrayList arrayList) {
        this.d = w22Var;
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
                ((bw1) this.d.k1).v6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            cda cdaVar = new cda();
            arrayList.add(cdaVar);
            ps6 ps6Var = (ps6) obj;
            String str = ps6Var.h;
            if (str != null) {
                cdaVar.c = str;
            } else {
                cdaVar.l = ps6Var;
            }
            cdaVar.e = ps6Var.c;
            cdaVar.k = ps6Var.s;
            CharSequence charSequence = ps6Var.I;
            cdaVar.d = charSequence != null ? charSequence.toString() : null;
            cdaVar.i = ps6Var.n;
            cdaVar.j = ps6Var.r;
            cdaVar.h = ps6Var.x;
            TLRPC.BotInlineResult botInlineResult = ps6Var.N;
            if (botInlineResult != null && ps6Var.H) {
                cdaVar.m = botInlineResult;
                cdaVar.n = ps6Var.O;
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
