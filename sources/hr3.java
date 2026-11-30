// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gfc b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ hr3(gfc gfcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gfcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                gfcVar.a(arrayList);
                break;
            default:
                if (gfcVar != null) {
                    gfcVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
