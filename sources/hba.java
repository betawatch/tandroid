// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class hba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cda b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ hba(cda cdaVar, String str, List list, byte b) {
        this.a = b;
        this.b = cdaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        cda cdaVar = this.b;
        switch (b) {
            case 0:
                cdaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                cdaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
