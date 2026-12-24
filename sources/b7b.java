// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d7b b;

    public /* synthetic */ b7b(d7b d7bVar, byte b) {
        this.a = b;
        this.b = d7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        d7b d7bVar = this.b;
        switch (b) {
            case 0:
                d7bVar.r = false;
                d7bVar.invalidate();
                d7bVar.a();
                d7bVar.c();
                break;
            case 1:
                d7bVar.invalidate();
                break;
            default:
                d7bVar.setMessageCell(null);
                ArrayList arrayList = d7bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((cd9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
