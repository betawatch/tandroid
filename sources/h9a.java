// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class h9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kba b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ h9a(kba kbaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = kbaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        kba kbaVar = this.b;
        switch (b) {
            case 0:
                kbaVar.getMessagesController().t3(arrayList, j);
                break;
            case 1:
                kbaVar.getMessagesController().t3(arrayList, j);
                break;
            default:
                kbaVar.getMessagesController().t3(arrayList, j);
                break;
        }
    }
}
