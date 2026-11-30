// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ks6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lt6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ ks6(lt6 lt6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = lt6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        lt6 lt6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ks6(lt6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                lt6Var.c(str, arrayList);
                break;
            default:
                lt6Var.c(str, arrayList);
                break;
        }
    }
}
