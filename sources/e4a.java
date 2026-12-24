// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class e4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h4a b;

    public /* synthetic */ e4a(h4a h4aVar, byte b) {
        this.a = b;
        this.b = h4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h4a h4aVar = this.b;
        switch (b) {
            case 0:
                h4aVar.o = false;
                h4aVar.l = false;
                break;
            case 1:
                h4aVar.o = false;
                break;
            case 2:
                h4aVar.k();
                break;
            case 3:
                h4aVar.g(false);
                break;
            default:
                if (!h4aVar.o) {
                    h4aVar.o = true;
                    ArrayList arrayList = new ArrayList(h4aVar.j);
                    en7 a0 = en7.a0(h4aVar.a);
                    a0.a.b(new za9(h4aVar, a0, arrayList, (byte) 17));
                    break;
                }
                break;
        }
    }
}
