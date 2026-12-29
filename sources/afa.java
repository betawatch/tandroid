// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class afa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oha b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ afa(oha ohaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                ohaVar.getMessagesController().w3(arrayList, j);
                break;
            case 1:
                ohaVar.getMessagesController().w3(arrayList, j);
                break;
            default:
                ohaVar.getMessagesController().w3(arrayList, j);
                break;
        }
    }
}
