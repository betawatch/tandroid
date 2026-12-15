// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ix6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jy6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ ix6(jy6 jy6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = jy6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        jy6 jy6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ix6(jy6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                jy6Var.i(str, arrayList);
                break;
            default:
                jy6Var.i(str, arrayList);
                break;
        }
    }
}
