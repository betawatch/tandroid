// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class gda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ifa b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ gda(ifa ifaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ifaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        ifa ifaVar = this.b;
        switch (b) {
            case 0:
                ifaVar.getMessagesController().t3(arrayList, j);
                break;
            case 1:
                ifaVar.getMessagesController().t3(arrayList, j);
                break;
            default:
                ifaVar.getMessagesController().t3(arrayList, j);
                break;
        }
    }
}
