// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class qea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tga b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ qea(tga tgaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = tgaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        tga tgaVar = this.b;
        switch (b) {
            case 0:
                tgaVar.getMessagesController().t3(arrayList, j);
                break;
            case 1:
                tgaVar.getMessagesController().t3(arrayList, j);
                break;
            default:
                tgaVar.getMessagesController().t3(arrayList, j);
                break;
        }
    }
}
