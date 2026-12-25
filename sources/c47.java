// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class c47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f57 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ c47(f57 f57Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = f57Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        f57 f57Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new c47(f57Var, arrayList, str, (byte) 2));
                break;
            case 1:
                f57Var.c(str, arrayList);
                break;
            default:
                f57Var.c(str, arrayList);
                break;
        }
    }
}
