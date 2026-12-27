// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t88 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ krd d;
    public final /* synthetic */ s88 e;

    public /* synthetic */ t88(Context context, int i, krd krdVar, s88 s88Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = krdVar;
        this.e = s88Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        s88 s88Var = this.e;
        switch (b) {
            case 0:
                x51 j = s88Var.j();
                u98.v(this.b, this.c, this.d, j, (String) obj, null);
                break;
            default:
                x51 j2 = s88Var.j();
                u98.v(this.b, this.c, this.d, j2, (String) obj, null);
                break;
        }
    }
}
