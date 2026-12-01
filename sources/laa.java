// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class laa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oca b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ laa(oca ocaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ocaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        oca ocaVar = this.b;
        switch (b) {
            case 0:
                ocaVar.getMessagesController().t3(arrayList, j);
                break;
            case 1:
                ocaVar.getMessagesController().t3(arrayList, j);
                break;
            default:
                ocaVar.getMessagesController().t3(arrayList, j);
                break;
        }
    }
}
