// default package

import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class th implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ege b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ th(ege egeVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = egeVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        ege egeVar = this.b;
        switch (b) {
            case 0:
                egeVar.a(hashMap);
                break;
            default:
                egeVar.a(hashMap);
                break;
        }
    }
}
