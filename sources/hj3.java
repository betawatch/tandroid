// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj3 implements um3, kw2 {
    public final /* synthetic */ lj3 a;

    public /* synthetic */ hj3(lj3 lj3Var) {
        this.a = lj3Var;
    }

    @Override // um3
    public final boolean K() {
        return false;
    }

    @Override // kw2
    public final void b(k2d k2dVar) {
        this.a.y0(k2dVar);
    }

    @Override // um3
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((bn7) arrayList.get(0)).a;
        if (!gj3.D(j)) {
            return true;
        }
        lj3 lj3Var = this.a;
        lj3Var.y0(lj3Var.getMessagesController().b2(Long.valueOf(j)));
        return true;
    }

    @Override // um3
    public final boolean w(an3 an3Var) {
        return false;
    }
}
