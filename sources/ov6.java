// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ov6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ ov6(pw6 pw6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = pw6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        pw6 pw6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new ov6(pw6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                pw6Var.e(str, arrayList);
                break;
            default:
                pw6Var.e(str, arrayList);
                break;
        }
    }
}
