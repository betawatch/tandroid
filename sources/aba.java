// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class aba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dda b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ aba(dda ddaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ddaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        dda ddaVar = this.b;
        switch (b) {
            case 0:
                ddaVar.getMessagesController().s3(arrayList, j);
                break;
            case 1:
                ddaVar.getMessagesController().s3(arrayList, j);
                break;
            default:
                ddaVar.getMessagesController().s3(arrayList, j);
                break;
        }
    }
}
