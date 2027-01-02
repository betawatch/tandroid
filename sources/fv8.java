// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv8 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xv8 b;

    public /* synthetic */ fv8(xv8 xv8Var, byte b) {
        this.a = b;
        this.b = xv8Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        xv8 xv8Var = this.b;
        switch (b) {
            case 0:
                xv8Var.f(true);
                rrf rrfVar = xv8Var.n;
                int i = ((hxc) obj).collection_id;
                rrfVar.f(i, xv8Var.e.f(i) + 1);
                e eVar = xv8Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                xv8Var.r();
                break;
            default:
                xv8Var.e.b(new fv8(xv8Var, (byte) 0), (String) obj);
                break;
        }
    }
}
