// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class uy6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ uy6(wz6 wz6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = wz6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        wz6 wz6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new uy6(wz6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                wz6Var.c(str, arrayList);
                break;
            default:
                wz6Var.c(str, arrayList);
                break;
        }
    }
}
