// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
