// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class uv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wv9 b;

    public /* synthetic */ uv9(wv9 wv9Var, byte b) {
        this.a = b;
        this.b = wv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wv9 wv9Var = this.b;
        switch (b) {
            case 0:
                wv9Var.o = false;
                wv9Var.l = false;
                break;
            case 1:
                wv9Var.o = false;
                break;
            case 2:
                wv9Var.k();
                break;
            case 3:
                wv9Var.g(false);
                break;
            default:
                if (!wv9Var.o) {
                    wv9Var.o = true;
                    ArrayList arrayList = new ArrayList(wv9Var.j);
                    rg7 a0 = rg7.a0(wv9Var.a);
                    a0.a.c(new hp9((Object) wv9Var, (Object) a0, (Object) arrayList, (byte) 7));
                    break;
                }
                break;
        }
    }
}
