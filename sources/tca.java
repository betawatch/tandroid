// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class tca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vea b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ tca(vea veaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = veaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        vea veaVar = this.b;
        switch (b) {
            case 0:
                veaVar.getMessagesController().t3(arrayList, j);
                break;
            case 1:
                veaVar.getMessagesController().t3(arrayList, j);
                break;
            default:
                veaVar.getMessagesController().t3(arrayList, j);
                break;
        }
    }
}
