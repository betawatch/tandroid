// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lja extends na9 {
    public final /* synthetic */ bja a;
    public final /* synthetic */ cja b;
    public final /* synthetic */ zla c;

    public lja(zla zlaVar, bja bjaVar, cja cjaVar) {
        this.c = zlaVar;
        this.a = bjaVar;
        this.b = cjaVar;
    }

    @Override // na9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.e1 = i != 0;
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        zla zlaVar = this.c;
        ola[] olaVarArr = zlaVar.w1;
        cja cjaVar = this.b;
        bja bjaVar = this.a;
        zlaVar.z(bjaVar, (u99) recyclerView, cjaVar);
        if (i2 != 0 && ((i4 = zlaVar.n0[0].F) == 0 || i4 == 5)) {
            olaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = bjaVar.F) == 0 || zla.j0(i3))) {
            zla.m1(bjaVar, olaVarArr, true);
        }
        bjaVar.h.N0(true);
        if (bjaVar.G != null) {
            bjaVar.invalidate();
        }
    }
}
