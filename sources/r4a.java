// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class r4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6a b;
    public final /* synthetic */ i5d c;
    public final /* synthetic */ long d;

    public /* synthetic */ r4a(u6a u6aVar, i5d i5dVar, long j, byte b) {
        this.a = b;
        this.b = u6aVar;
        this.c = i5dVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        i5d i5dVar = this.c;
        u6a u6aVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(i5dVar.message.id));
                u6aVar.getMessagesStorage().k2(-j, arrayList, true, -1, 0, false, null);
                break;
            default:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(i5dVar.message.id));
                u6aVar.getMessagesStorage().k2(-j, arrayList2, true, -1, 0, false, null);
                break;
        }
    }
}
