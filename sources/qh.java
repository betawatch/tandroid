// default package

import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class qh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ubf b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ qh(ubf ubfVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = ubfVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                ubfVar.a(hashMap);
                break;
            default:
                ubfVar.a(hashMap);
                break;
        }
    }
}
