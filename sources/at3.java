// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class at3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkc b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ at3(fkc fkcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = fkcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.a(arrayList);
                break;
            default:
                if (fkcVar != null) {
                    fkcVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
