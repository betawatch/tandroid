// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im3 b;

    public /* synthetic */ hm3(im3 im3Var, byte b) {
        this.a = b;
        this.b = im3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        im3 im3Var = this.b;
        switch (b) {
            case 0:
                im3Var.c = false;
                im3Var.b.run();
                ArrayList arrayList = im3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - im3Var.f > 3600000) {
                    arrayList.clear();
                    im3Var.e = false;
                    im3Var.g = null;
                    im3Var.a();
                    break;
                }
                break;
            default:
                im3Var.i = false;
                break;
        }
    }
}
