// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r49 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ qic c;
    public final /* synthetic */ e d;

    public /* synthetic */ r49(String str, qic qicVar, e eVar) {
        this.b = str;
        this.c = qicVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        qic qicVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                u49.p(eVar, 0, new r49(str, qicVar, eVar));
                break;
            default:
                if (str == null) {
                    c41.b0(eVar).N(qf6.M0(2131745574, null), qf6.M0(2131751062, null)).j();
                    break;
                } else {
                    qicVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ r49(e eVar, String str, qic qicVar) {
        this.d = eVar;
        this.b = str;
        this.c = qicVar;
    }
}
