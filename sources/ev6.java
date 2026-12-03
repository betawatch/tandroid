// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class ev6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ ev6(fw6 fw6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = fw6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        fw6 fw6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new ev6(fw6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                fw6Var.b(str, arrayList);
                break;
            default:
                fw6Var.b(str, arrayList);
                break;
        }
    }
}
