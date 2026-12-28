// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a29 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t29 b;

    public /* synthetic */ a29(t29 t29Var, byte b) {
        this.a = b;
        this.b = t29Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        t29 t29Var = this.b;
        switch (b) {
            case 0:
                t29Var.f(true);
                sff sffVar = t29Var.n;
                int i = ((iqc) obj).collection_id;
                sffVar.f(i, t29Var.e.f(i) + 1);
                e eVar = t29Var.a;
                if (eVar instanceof ProfileActivity) {
                    ((ProfileActivity) eVar).H3(true);
                }
                t29Var.r();
                break;
            default:
                t29Var.e.b(new a29(t29Var, (byte) 0), (String) obj);
                break;
        }
    }
}
