// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mx6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ mx6(ny6 ny6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = ny6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        ny6 ny6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new mx6(ny6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                ny6Var.i(str, arrayList);
                break;
            default:
                ny6Var.i(str, arrayList);
                break;
        }
    }
}
