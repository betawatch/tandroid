// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class fma extends fd9 {
    public final /* synthetic */ vla a;
    public final /* synthetic */ wla b;
    public final /* synthetic */ uoa c;

    public fma(uoa uoaVar, vla vlaVar, wla wlaVar) {
        this.c = uoaVar;
        this.a = vlaVar;
        this.b = wlaVar;
    }

    @Override // fd9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.e1 = i != 0;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        uoa uoaVar = this.c;
        joa[] joaVarArr = uoaVar.w1;
        wla wlaVar = this.b;
        vla vlaVar = this.a;
        uoaVar.z(vlaVar, (mc9) recyclerView, wlaVar);
        if (i2 != 0 && ((i4 = uoaVar.n0[0].F) == 0 || i4 == 5)) {
            joaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = vlaVar.F) == 0 || uoa.j0(i3))) {
            uoa.m1(vlaVar, joaVarArr, true);
        }
        vlaVar.h.P0(true);
        if (vlaVar.G != null) {
            vlaVar.invalidate();
        }
    }
}
