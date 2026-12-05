// default package

import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkc b;
    public final /* synthetic */ HashMap c;

    public /* synthetic */ hg(fkc fkcVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = fkcVar;
        this.c = hashMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.a(hashMap);
                break;
            default:
                fkcVar.a(hashMap);
                break;
        }
    }
}
