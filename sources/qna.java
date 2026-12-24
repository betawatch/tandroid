// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class qna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eqa b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ qna(eqa eqaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                eqaVar.getMessagesController().x3(arrayList, j);
                break;
            case 1:
                eqaVar.getMessagesController().x3(arrayList, j);
                break;
            default:
                eqaVar.getMessagesController().x3(arrayList, j);
                break;
        }
    }
}
