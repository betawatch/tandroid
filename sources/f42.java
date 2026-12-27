// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f42 implements zp8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ t42 d;

    public f42(t42 t42Var, HashMap hashMap, ArrayList arrayList) {
        this.d = t42Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // zp8
    public final void U(int i, boolean z, boolean z2) {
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
                ((rx1) this.d.n1).C6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            vpa vpaVar = new vpa();
            arrayList.add(vpaVar);
            x17 x17Var = (x17) obj;
            String str = x17Var.h;
            if (str != null) {
                vpaVar.c = str;
            } else {
                vpaVar.l = x17Var;
            }
            vpaVar.e = x17Var.c;
            vpaVar.k = x17Var.s;
            CharSequence charSequence = x17Var.I;
            vpaVar.d = charSequence != null ? charSequence.toString() : null;
            vpaVar.i = x17Var.n;
            vpaVar.j = x17Var.r;
            vpaVar.h = x17Var.x;
            TLRPC.BotInlineResult botInlineResult = x17Var.N;
            if (botInlineResult != null && x17Var.H) {
                vpaVar.m = botInlineResult;
                vpaVar.n = x17Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // zp8
    public final boolean g() {
        return true;
    }

    @Override // zp8
    public final void Q() {
    }

    @Override // zp8
    public final void u() {
    }

    @Override // zp8
    public final void x(Editable editable) {
    }
}
