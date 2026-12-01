// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class kaa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nca b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ kaa(nca ncaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ncaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        nca ncaVar = this.b;
        switch (b) {
            case 0:
                ncaVar.getMessagesController().t3(arrayList, j);
                break;
            case 1:
                ncaVar.getMessagesController().t3(arrayList, j);
                break;
            default:
                ncaVar.getMessagesController().t3(arrayList, j);
                break;
        }
    }
}
