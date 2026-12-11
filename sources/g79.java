// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g79 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ xkc c;
    public final /* synthetic */ e d;

    public /* synthetic */ g79(String str, xkc xkcVar, e eVar) {
        this.b = str;
        this.c = xkcVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        xkc xkcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                i79.p(eVar, 0, new g79(str, xkcVar, eVar));
                break;
            default:
                if (str == null) {
                    m41.b0(eVar).N(jh6.M0(2131745517, null), jh6.M0(2131751064, null)).j();
                    break;
                } else {
                    xkcVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ g79(e eVar, String str, xkc xkcVar) {
        this.d = eVar;
        this.b = str;
        this.c = xkcVar;
    }
}
