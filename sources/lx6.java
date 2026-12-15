// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class lx6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ lx6(my6 my6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = my6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        my6 my6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new lx6(my6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                my6Var.i(str, arrayList);
                break;
            default:
                my6Var.i(str, arrayList);
                break;
        }
    }
}
