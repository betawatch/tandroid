// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class q04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r04 b;

    public /* synthetic */ q04(r04 r04Var, byte b) {
        this.a = b;
        this.b = r04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r04 r04Var = this.b;
        switch (b) {
            case 0:
                r04Var.f.dismiss();
                break;
            default:
                t04 t04Var = r04Var.f;
                t04Var.dismiss();
                e eVar = t04Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    pvb.x(null, 2131754428, h41.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
