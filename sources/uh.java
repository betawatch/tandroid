// default package

import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class uh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kyc b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ uh(kyc kycVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = kycVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                kycVar.a(hashMap);
                break;
            default:
                kycVar.a(hashMap);
                break;
        }
    }
}
