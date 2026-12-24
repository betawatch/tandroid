// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ia9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ cqc c;
    public final /* synthetic */ e d;

    public /* synthetic */ ia9(String str, cqc cqcVar, e eVar) {
        this.b = str;
        this.c = cqcVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        cqc cqcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ka9.p(eVar, 0, new ia9(str, cqcVar, eVar));
                break;
            default:
                if (str == null) {
                    j41.b0(eVar).N(wi6.M0(2131745451, null), wi6.M0(2131751061, null)).j();
                    break;
                } else {
                    cqcVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ ia9(e eVar, String str, cqc cqcVar) {
        this.d = eVar;
        this.b = str;
        this.c = cqcVar;
    }
}
