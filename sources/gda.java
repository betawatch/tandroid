// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class gda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vfa b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ gda(vfa vfaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                vfaVar.getMessagesController().y3(arrayList, j);
                break;
            case 1:
                vfaVar.getMessagesController().y3(arrayList, j);
                break;
            default:
                vfaVar.getMessagesController().y3(arrayList, j);
                break;
        }
    }
}
