// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ex6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o53 b;
    public final /* synthetic */ lw6 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ gx6 e;

    public /* synthetic */ ex6(gx6 gx6Var, o53 o53Var, lw6 lw6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = gx6Var;
        this.b = o53Var;
        this.c = lw6Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        lw6 lw6Var = this.c;
        gx6 gx6Var = this.e;
        o53 o53Var = this.b;
        switch (b) {
            case 0:
                o53Var.b0(gx6Var, lw6Var, arrayList);
                break;
            default:
                o53Var.b0(gx6Var, lw6Var, arrayList);
                break;
        }
    }
}
