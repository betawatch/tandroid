// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class m4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6a b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ m4a(u6a u6aVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = u6aVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        u6a u6aVar = this.b;
        switch (b) {
            case 0:
                u6aVar.getMessagesController().w3(arrayList, j);
                break;
            case 1:
                u6aVar.getMessagesController().w3(arrayList, j);
                break;
            default:
                u6aVar.getMessagesController().w3(arrayList, j);
                break;
        }
    }
}
