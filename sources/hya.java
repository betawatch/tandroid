// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hya extends go9 {
    public final /* synthetic */ zxa a;
    public final /* synthetic */ aya b;
    public final /* synthetic */ t0b c;

    public hya(t0b t0bVar, zxa zxaVar, aya ayaVar) {
        this.c = t0bVar;
        this.a = zxaVar;
        this.b = ayaVar;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.U0 = i != 0;
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        t0b t0bVar = this.c;
        i0b[] i0bVarArr = t0bVar.i1;
        aya ayaVar = this.b;
        zxa zxaVar = this.a;
        t0bVar.A(zxaVar, (pn9) recyclerView, ayaVar);
        if (i2 != 0 && ((i4 = t0bVar.b0[0].y) == 0 || i4 == 5)) {
            i0bVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = zxaVar.y) == 0 || t0b.m0(i3))) {
            t0b.s1(zxaVar, i0bVarArr, true);
        }
        zxaVar.h.S0(true);
        if (zxaVar.H != null) {
            zxaVar.invalidate();
        }
    }
}
