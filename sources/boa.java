// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class boa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wpa b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ boa(wpa wpaVar, String str, List list, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                wpaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                wpaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
