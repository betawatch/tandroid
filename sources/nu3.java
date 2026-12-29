// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ubf b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ nu3(ubf ubfVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ubfVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                ubfVar.a(arrayList);
                break;
            default:
                if (ubfVar != null) {
                    ubfVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
