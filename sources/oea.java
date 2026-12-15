// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class oea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rga b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ oea(rga rgaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = rgaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        rga rgaVar = this.b;
        switch (b) {
            case 0:
                rgaVar.getMessagesController().t3(arrayList, j);
                break;
            case 1:
                rgaVar.getMessagesController().t3(arrayList, j);
                break;
            default:
                rgaVar.getMessagesController().t3(arrayList, j);
                break;
        }
    }
}
