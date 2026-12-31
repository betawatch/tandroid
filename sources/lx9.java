// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class lx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px9 b;

    public /* synthetic */ lx9(px9 px9Var, byte b) {
        this.a = b;
        this.b = px9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        px9 px9Var = this.b;
        switch (b) {
            case 0:
                px9Var.o = false;
                px9Var.l = false;
                break;
            case 1:
                px9Var.o = false;
                break;
            case 2:
                px9Var.k();
                break;
            case 3:
                px9Var.g(false);
                break;
            default:
                if (!px9Var.o) {
                    px9Var.o = true;
                    ArrayList arrayList = new ArrayList(px9Var.j);
                    wi7 c0 = wi7.c0(px9Var.a);
                    c0.a.b(new yy8(px9Var, c0, arrayList, (byte) 20));
                    break;
                }
                break;
        }
    }
}
