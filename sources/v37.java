// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class v37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z47 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ v37(z47 z47Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = z47Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        z47 z47Var = this.b;
        switch (b) {
            case 0:
                an.h3(new v37(z47Var, arrayList, str, (byte) 2));
                break;
            case 1:
                z47Var.c(str, arrayList);
                break;
            default:
                z47Var.c(str, arrayList);
                break;
        }
    }
}
