// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class eja extends da9 {
    public final /* synthetic */ uia a;
    public final /* synthetic */ via b;
    public final /* synthetic */ sla c;

    public eja(sla slaVar, uia uiaVar, via viaVar) {
        this.c = slaVar;
        this.a = uiaVar;
        this.b = viaVar;
    }

    @Override // da9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.e1 = i != 0;
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        sla slaVar = this.c;
        hla[] hlaVarArr = slaVar.w1;
        via viaVar = this.b;
        uia uiaVar = this.a;
        slaVar.z(uiaVar, (l99) recyclerView, viaVar);
        if (i2 != 0 && ((i4 = slaVar.n0[0].F) == 0 || i4 == 5)) {
            hlaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = uiaVar.F) == 0 || sla.j0(i3))) {
            sla.m1(uiaVar, hlaVarArr, true);
        }
        uiaVar.h.O0(true);
        if (uiaVar.G != null) {
            uiaVar.invalidate();
        }
    }
}
