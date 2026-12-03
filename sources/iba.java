// default package

import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
