// default package

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class aea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vfa b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ aea(vfa vfaVar, String str, List list, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                vfaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                vfaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
