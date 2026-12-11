// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class oda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ifa b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ oda(ifa ifaVar, String str, List list, byte b) {
        this.a = b;
        this.b = ifaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        ifa ifaVar = this.b;
        switch (b) {
            case 0:
                ifaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                ifaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
