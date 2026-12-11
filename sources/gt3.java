// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xkc b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ gt3(xkc xkcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xkcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                xkcVar.a(arrayList);
                break;
            default:
                if (xkcVar != null) {
                    xkcVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
