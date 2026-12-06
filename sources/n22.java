// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n22 implements xf8 {
    public boolean a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ b32 d;

    public n22(b32 b32Var, HashMap hashMap, ArrayList arrayList) {
        this.d = b32Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // xf8
    public final boolean e() {
        return true;
    }

    @Override // xf8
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
                ((gw1) this.d.k1).v6(i, arrayList, z2);
                return;
            }
            Object obj = hashMap.get(arrayList2.get(i2));
            uea ueaVar = new uea();
            arrayList.add(ueaVar);
            gt6 gt6Var = (gt6) obj;
            String str = gt6Var.h;
            if (str != null) {
                ueaVar.c = str;
            } else {
                ueaVar.l = gt6Var;
            }
            ueaVar.e = gt6Var.c;
            ueaVar.k = gt6Var.s;
            CharSequence charSequence = gt6Var.I;
            ueaVar.d = charSequence != null ? charSequence.toString() : null;
            ueaVar.i = gt6Var.n;
            ueaVar.j = gt6Var.r;
            ueaVar.h = gt6Var.x;
            TLRPC.BotInlineResult botInlineResult = gt6Var.N;
            if (botInlineResult != null && gt6Var.H) {
                ueaVar.m = botInlineResult;
                ueaVar.n = gt6Var.O;
            }
            System.currentTimeMillis();
            i2++;
        }
    }

    @Override // xf8
    public final void g() {
    }

    @Override // xf8
    public final void k(Editable editable) {
    }

    @Override // xf8
    public final void o() {
    }
}
