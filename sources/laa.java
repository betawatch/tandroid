// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
