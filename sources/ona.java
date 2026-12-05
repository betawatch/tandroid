// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ona extends ke9 {
    public final /* synthetic */ ena a;
    public final /* synthetic */ fna b;
    public final /* synthetic */ bqa c;

    public ona(bqa bqaVar, ena enaVar, fna fnaVar) {
        this.c = bqaVar;
        this.a = enaVar;
        this.b = fnaVar;
    }

    @Override // ke9
    public final void a(RecyclerView recyclerView, int i) {
        this.c.e1 = i != 0;
    }

    @Override // ke9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        bqa bqaVar = this.c;
        qpa[] qpaVarArr = bqaVar.w1;
        fna fnaVar = this.b;
        ena enaVar = this.a;
        bqaVar.A(enaVar, (td9) recyclerView, fnaVar);
        if (i2 != 0 && ((i4 = bqaVar.n0[0].F) == 0 || i4 == 5)) {
            qpaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = enaVar.F) == 0 || bqa.m0(i3))) {
            bqa.q1(enaVar, qpaVarArr, true);
        }
        enaVar.h.P0(true);
        if (enaVar.G != null) {
            enaVar.invalidate();
        }
    }
}
