// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class jna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ epa b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ jna(epa epaVar, String str, List list, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        epa epaVar = this.b;
        switch (b) {
            case 0:
                epaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                epaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
