// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o19 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ gfc c;
    public final /* synthetic */ e d;

    public /* synthetic */ o19(String str, gfc gfcVar, e eVar) {
        this.b = str;
        this.c = gfcVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        gfc gfcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                q19.p(eVar, 0, new o19(str, gfcVar, eVar));
                break;
            default:
                if (str == null) {
                    e31.b0(eVar).N(sc6.M0(2131745581, null), sc6.M0(2131751062, null)).j();
                    break;
                } else {
                    gfcVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ o19(e eVar, String str, gfc gfcVar) {
        this.d = eVar;
        this.b = str;
        this.c = gfcVar;
    }
}
