// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mfa extends p89 {
    public final /* synthetic */ ffa a;
    public final /* synthetic */ gfa b;
    public final /* synthetic */ yga c;

    public mfa(yga ygaVar, ffa ffaVar, gfa gfaVar) {
        this.c = ygaVar;
        this.a = ffaVar;
        this.b = gfaVar;
    }

    @Override // p89
    public final void a(RecyclerView recyclerView, int i) {
        this.c.U0 = i != 0;
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        yga ygaVar = this.c;
        pga[] pgaVarArr = ygaVar.i1;
        gfa gfaVar = this.b;
        ffa ffaVar = this.a;
        ygaVar.A(ffaVar, (a89) recyclerView, gfaVar);
        if (i2 != 0 && ((i4 = ygaVar.b0[0].y) == 0 || i4 == 5)) {
            pgaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = ffaVar.y) == 0 || yga.n0(i3))) {
            yga.t1(ffaVar, pgaVarArr, true);
        }
        ffaVar.h.S0(true);
        if (ffaVar.H != null) {
            ffaVar.invalidate();
        }
    }
}
