// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class su7 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ wqb d;
    public final /* synthetic */ ru7 e;

    public /* synthetic */ su7(Context context, int i, wqb wqbVar, ru7 ru7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = wqbVar;
        this.e = ru7Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        ru7 ru7Var = this.e;
        switch (b) {
            case 0:
                d41 j = ru7Var.j();
                nv7.t(this.b, this.c, this.d, j, (String) obj, null);
                break;
            default:
                d41 j2 = ru7Var.j();
                nv7.t(this.b, this.c, this.d, j2, (String) obj, null);
                break;
        }
    }
}
