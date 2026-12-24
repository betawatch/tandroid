// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kyc b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ ux3(kyc kycVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = kycVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                kycVar.a(arrayList);
                break;
            default:
                if (kycVar != null) {
                    kycVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
