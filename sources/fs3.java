// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ shc b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ fs3(shc shcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = shcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                shcVar.a(arrayList);
                break;
            default:
                if (shcVar != null) {
                    shcVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
