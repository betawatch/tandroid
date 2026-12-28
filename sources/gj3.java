// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj3 implements tm3, jw2 {
    public final /* synthetic */ kj3 a;

    public /* synthetic */ gj3(kj3 kj3Var) {
        this.a = kj3Var;
    }

    @Override // tm3
    public final boolean K() {
        return false;
    }

    @Override // jw2
    public final void b(qzc qzcVar) {
        this.a.y0(qzcVar);
    }

    @Override // tm3
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((wl7) arrayList.get(0)).a;
        if (!fj3.D(j)) {
            return true;
        }
        kj3 kj3Var = this.a;
        kj3Var.y0(kj3Var.getMessagesController().b2(Long.valueOf(j)));
        return true;
    }

    @Override // tm3
    public final boolean w(zm3 zm3Var) {
        return false;
    }
}
