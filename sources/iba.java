// default package

import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class iba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dda b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ iba(dda ddaVar, String str, List list, byte b) {
        this.a = b;
        this.b = ddaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        dda ddaVar = this.b;
        switch (b) {
            case 0:
                ddaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                ddaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
