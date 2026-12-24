// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class aga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pia b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ aga(pia piaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = piaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                piaVar.getMessagesController().v3(arrayList, j);
                break;
            case 1:
                piaVar.getMessagesController().v3(arrayList, j);
                break;
            default:
                piaVar.getMessagesController().v3(arrayList, j);
                break;
        }
    }
}
