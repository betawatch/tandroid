// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b69 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ fkc c;
    public final /* synthetic */ e d;

    public /* synthetic */ b69(String str, fkc fkcVar, e eVar) {
        this.b = str;
        this.c = fkcVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        fkc fkcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                d69.p(eVar, 0, new b69(str, fkcVar, eVar));
                break;
            default:
                if (str == null) {
                    c41.b0(eVar).N(ag6.M0(2131745533, null), ag6.M0(2131751062, null)).j();
                    break;
                } else {
                    fkcVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ b69(e eVar, String str, fkc fkcVar) {
        this.d = eVar;
        this.b = str;
        this.c = fkcVar;
    }
}
