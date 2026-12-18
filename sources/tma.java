// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ noa b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ tma(noa noaVar, String str, List list, byte b) {
        this.a = b;
        this.b = noaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        noa noaVar = this.b;
        switch (b) {
            case 0:
                noaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                noaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
