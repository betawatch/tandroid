// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class qca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kea b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ qca(kea keaVar, String str, List list, byte b) {
        this.a = b;
        this.b = keaVar;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        List list = this.d;
        String str = this.c;
        kea keaVar = this.b;
        switch (b) {
            case 0:
                keaVar.r.remove(str);
                list.remove(str);
                break;
            default:
                keaVar.r.remove(str);
                list.remove(str);
                break;
        }
    }
}
