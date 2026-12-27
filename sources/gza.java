// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gza extends fp9 {
    public final /* synthetic */ yya a;
    public final /* synthetic */ zya b;
    public final /* synthetic */ s1b c;

    public gza(s1b s1bVar, yya yyaVar, zya zyaVar) {
        this.c = s1bVar;
        this.a = yyaVar;
        this.b = zyaVar;
    }

    @Override // fp9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.U0 = i != 0;
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        s1b s1bVar = this.c;
        h1b[] h1bVarArr = s1bVar.i1;
        zya zyaVar = this.b;
        yya yyaVar = this.a;
        s1bVar.A(yyaVar, (oo9) recyclerView, zyaVar);
        if (i2 != 0 && ((i4 = s1bVar.b0[0].y) == 0 || i4 == 5)) {
            h1bVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = yyaVar.y) == 0 || s1b.m0(i3))) {
            s1b.s1(yyaVar, h1bVarArr, true);
        }
        yyaVar.h.S0(true);
        if (yyaVar.H != null) {
            yyaVar.invalidate();
        }
    }
}
