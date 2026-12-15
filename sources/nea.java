// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class nea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qga b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ nea(qga qgaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qgaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        qga qgaVar = this.b;
        switch (b) {
            case 0:
                qgaVar.getMessagesController().t3(arrayList, j);
                break;
            case 1:
                qgaVar.getMessagesController().t3(arrayList, j);
                break;
            default:
                qgaVar.getMessagesController().t3(arrayList, j);
                break;
        }
    }
}
