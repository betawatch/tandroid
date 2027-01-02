// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class dt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ht9 b;

    public /* synthetic */ dt9(ht9 ht9Var, byte b) {
        this.a = b;
        this.b = ht9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ht9 ht9Var = this.b;
        switch (b) {
            case 0:
                ht9Var.o = false;
                ht9Var.l = false;
                break;
            case 1:
                ht9Var.o = false;
                break;
            case 2:
                ht9Var.k();
                break;
            case 3:
                ht9Var.g(false);
                break;
            default:
                if (!ht9Var.o) {
                    ht9Var.o = true;
                    ArrayList arrayList = new ArrayList(ht9Var.j);
                    hg7 c0 = hg7.c0(ht9Var.a);
                    c0.a.b(new qv8(ht9Var, c0, arrayList, (byte) 20));
                    break;
                }
                break;
        }
    }
}
