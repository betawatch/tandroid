// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class et6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ et6(fu6 fu6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = fu6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        fu6 fu6Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new et6(fu6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                fu6Var.c(str, arrayList);
                break;
            default:
                fu6Var.c(str, arrayList);
                break;
        }
    }
}
