// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh3 implements dl3, vu2 {
    public final /* synthetic */ uh3 a;

    public /* synthetic */ qh3(uh3 uh3Var) {
        this.a = uh3Var;
    }

    @Override // dl3
    public final boolean J() {
        return false;
    }

    @Override // vu2
    public final void b(s8d s8dVar) {
        this.a.x0(s8dVar);
    }

    @Override // dl3
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((vi7) arrayList.get(0)).a;
        if (!nth.D(j)) {
            return true;
        }
        uh3 uh3Var = this.a;
        uh3Var.x0(uh3Var.getMessagesController().b2(Long.valueOf(j)));
        return true;
    }

    @Override // dl3
    public final boolean w(jl3 jl3Var) {
        return false;
    }
}
