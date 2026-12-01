// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ku6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lv6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ ku6(lv6 lv6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = lv6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        lv6 lv6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ku6(lv6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                lv6Var.f(str, arrayList);
                break;
            default:
                lv6Var.f(str, arrayList);
                break;
        }
    }
}
