// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng3 implements xj3, xt2 {
    public final /* synthetic */ rg3 a;

    public /* synthetic */ ng3(rg3 rg3Var) {
        this.a = rg3Var;
    }

    @Override // xj3
    public final boolean I() {
        return false;
    }

    @Override // xt2
    public final void b(w8d w8dVar) {
        this.a.y0(w8dVar);
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((gg7) arrayList.get(0)).a;
        if (!pth.D(j)) {
            return true;
        }
        rg3 rg3Var = this.a;
        rg3Var.y0(rg3Var.getMessagesController().b2(Long.valueOf(j)));
        return true;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        return false;
    }
}
