// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class m3f implements gi6 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ dc7 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ String f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ xma h;
    public final /* synthetic */ qz6 i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ x3f k;

    public m3f(x3f x3fVar, boolean[] zArr, boolean z, dc7 dc7Var, String str, int[] iArr, String str2, boolean z2, xma xmaVar, qz6 qz6Var, boolean z3) {
        this.k = x3fVar;
        this.a = zArr;
        this.b = z;
        this.c = dc7Var;
        this.d = str;
        this.e = iArr;
        this.f = str2;
        this.g = z2;
        this.h = xmaVar;
        this.i = qz6Var;
        this.j = z3;
    }

    @Override // gi6
    public final void a(ii6 ii6Var) {
        li6 li6Var;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i;
        dc7 dc7Var = this.c;
        if (this.a[0] || !this.b) {
            return;
        }
        try {
            li6Var = mi6.k(ii6Var, yle.i2, dc7Var.q1());
        } catch (Exception e) {
            ug4.g(e, true);
            li6Var = null;
        }
        x3f x3fVar = this.k;
        x3fVar.N.put(this.d, ii6Var);
        int[] iArr = this.e;
        if (li6Var != null && iArr[0] == li6Var.c && li6Var.d <= iArr[1] && dc7Var.k.translatedUntranslatedStart >= 0) {
            ex7.f(x3fVar.currentAccount).k(ex7.P1, dc7Var);
            return;
        }
        iArr[0] = li6Var == null ? -1 : li6Var.c;
        iArr[1] = li6Var != null ? li6Var.d : -1;
        if (li6Var == null) {
            TLRPC.TL_textWithEntities tL_textWithEntities2 = ii6Var.a;
            i = ii6Var.b;
            tL_textWithEntities = tL_textWithEntities2;
        } else {
            tL_textWithEntities = li6Var.a;
            i = li6Var.b;
        }
        x3fVar.a(this.c, false, tL_textWithEntities, Math.max(0, i), this.f, this.g, false);
    }

    @Override // gi6
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities) {
        if (this.a[0]) {
            return;
        }
        this.h.run();
        x3f x3fVar = this.k;
        HashMap hashMap = x3fVar.N;
        String str = this.d;
        hashMap.remove(str);
        if (tL_textWithEntities != null && this.b) {
            x3fVar.O.add(str);
        }
        if (tL_textWithEntities != null) {
            x3fVar.a(this.c, this.j, tL_textWithEntities, -1, this.f, this.g, true);
        } else {
            this.i.run();
            ex7.e().k(ex7.Y4, 1, fj6.M0(2131743361, null));
        }
    }
}
