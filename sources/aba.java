// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
