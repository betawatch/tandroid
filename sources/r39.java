// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class r39 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l49 b;

    public /* synthetic */ r39(l49 l49Var, byte b) {
        this.a = b;
        this.b = l49Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        l49 l49Var = this.b;
        switch (b) {
            case 0:
                l49Var.f(true);
                pjf pjfVar = l49Var.n;
                int i = ((atc) obj).collection_id;
                pjfVar.f(i, l49Var.e.f(i) + 1);
                e eVar = l49Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                l49Var.r();
                break;
            default:
                l49Var.e.b(new r39(l49Var, (byte) 0), (String) obj);
                break;
        }
    }
}
