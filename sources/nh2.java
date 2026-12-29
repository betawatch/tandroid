// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nh2 implements fj5 {
    public final /* synthetic */ lj5 a;
    public final /* synthetic */ vh2 b;

    public nh2(vh2 vh2Var, lj5 lj5Var) {
        this.b = vh2Var;
        this.a = lj5Var;
    }

    @Override // fj5
    public final void e(k2d k2dVar) {
        this.b.F0(k2dVar.id, null, null, null, "", true, 0, false);
    }

    @Override // fj5
    public final void h(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        vh2 vh2Var = this.b;
        vh2Var.getMessagesController().l(vh2Var.n, vh2Var, arrayList, i, new px(this, (byte) 6), new c62((byte) 1), null);
    }
}
