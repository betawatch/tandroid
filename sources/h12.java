// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class h12 implements hb8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ s12 d;

    public h12(s12 s12Var, HashMap hashMap, ArrayList arrayList) {
        this.d = s12Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // hb8
    public final void C(int i, boolean z, boolean z2) {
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
            daa daaVar = new daa();
            arrayList.add(daaVar);
            vp6 vp6Var = (vp6) obj;
            String str = vp6Var.h;
            if (str != null) {
                daaVar.c = str;
            } else {
                daaVar.l = vp6Var;
            }
            daaVar.e = vp6Var.c;
            daaVar.k = vp6Var.s;
            CharSequence charSequence = vp6Var.I;
            daaVar.d = charSequence != null ? charSequence.toString() : null;
            daaVar.i = vp6Var.n;
            daaVar.j = vp6Var.r;
            daaVar.h = vp6Var.x;
            TLRPC.BotInlineResult botInlineResult = vp6Var.N;
            if (botInlineResult != null && vp6Var.H) {
                daaVar.m = botInlineResult;
                daaVar.n = vp6Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // hb8
    public final boolean f() {
        return true;
    }

    @Override // hb8
    public final void h() {
    }

    @Override // hb8
    public final void y() {
    }

    @Override // hb8
    public final void l(Editable editable) {
    }
}
