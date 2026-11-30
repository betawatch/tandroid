// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class a8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eaa b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ a8a(eaa eaaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = eaaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        eaa eaaVar = this.b;
        switch (b) {
            case 0:
                eaaVar.getMessagesController().t3(arrayList, j);
                break;
            case 1:
                eaaVar.getMessagesController().t3(arrayList, j);
                break;
            default:
                eaaVar.getMessagesController().t3(arrayList, j);
                break;
        }
    }
}
