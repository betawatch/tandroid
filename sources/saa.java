// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class saa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nca b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ saa(nca ncaVar, String str, List list, byte b) {
        this.a = b;
        this.b = ncaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        nca ncaVar = this.b;
        switch (b) {
            case 0:
                ncaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                ncaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
