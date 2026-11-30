// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv7 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ trb d;
    public final /* synthetic */ pv7 e;

    public /* synthetic */ qv7(Context context, int i, trb trbVar, pv7 pv7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = trbVar;
        this.e = pv7Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        pv7 pv7Var = this.e;
        switch (b) {
            case 0:
                e31 j = pv7Var.j();
                lw7.t(this.b, this.c, this.d, j, (String) obj, null);
                break;
            default:
                e31 j2 = pv7Var.j();
                lw7.t(this.b, this.c, this.d, j2, (String) obj, null);
                break;
        }
    }
}
