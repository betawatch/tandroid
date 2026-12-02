// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx7 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ stb d;
    public final /* synthetic */ kx7 e;

    public /* synthetic */ lx7(Context context, int i, stb stbVar, kx7 kx7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = stbVar;
        this.e = kx7Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        kx7 kx7Var = this.e;
        switch (b) {
            case 0:
                b41 j = kx7Var.j();
                gy7.t(this.b, this.c, this.d, j, (String) obj, null);
                break;
            default:
                b41 j2 = kx7Var.j();
                gy7.t(this.b, this.c, this.d, j2, (String) obj, null);
                break;
        }
    }
}
