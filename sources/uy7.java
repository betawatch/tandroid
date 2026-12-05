// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy7 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ hvb d;
    public final /* synthetic */ ty7 e;

    public /* synthetic */ uy7(Context context, int i, hvb hvbVar, ty7 ty7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = hvbVar;
        this.e = ty7Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        ty7 ty7Var = this.e;
        switch (b) {
            case 0:
                c41 j = ty7Var.j();
                pz7.u(this.b, this.c, this.d, j, (String) obj, null);
                break;
            default:
                c41 j2 = ty7Var.j();
                pz7.u(this.b, this.c, this.d, j2, (String) obj, null);
                break;
        }
    }
}
