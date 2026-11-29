// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class h8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jaa b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ h8a(jaa jaaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.getMessagesController().u3(arrayList, j);
                break;
            case 1:
                jaaVar.getMessagesController().u3(arrayList, j);
                break;
            default:
                jaaVar.getMessagesController().u3(arrayList, j);
                break;
        }
    }
}
