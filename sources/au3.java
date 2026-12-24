// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class au3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cqc b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ au3(cqc cqcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cqcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        cqc cqcVar = this.b;
        switch (b) {
            case 0:
                cqcVar.a(arrayList);
                break;
            default:
                if (cqcVar != null) {
                    cqcVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
