// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class nw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ox6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ nw6(ox6 ox6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = ox6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        ox6 ox6Var = this.b;
        switch (b) {
            case 0:
                am.f3(new nw6(ox6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                ox6Var.h(str, arrayList);
                break;
            default:
                ox6Var.h(str, arrayList);
                break;
        }
    }
}
