// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class es3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rfc b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ es3(rfc rfcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = rfcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        rfc rfcVar = this.b;
        switch (b) {
            case 0:
                rfcVar.a(arrayList);
                break;
            default:
                if (rfcVar != null) {
                    rfcVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
