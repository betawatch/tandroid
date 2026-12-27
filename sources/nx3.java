// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ege b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ nx3(ege egeVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = egeVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ege egeVar = this.b;
        switch (b) {
            case 0:
                egeVar.a(arrayList);
                break;
            default:
                if (egeVar != null) {
                    egeVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
