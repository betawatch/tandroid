// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class p8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jaa b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ p8a(jaa jaaVar, String str, List list, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                jaaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
