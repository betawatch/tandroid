// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v29 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ ngc c;
    public final /* synthetic */ e d;

    public /* synthetic */ v29(String str, ngc ngcVar, e eVar) {
        this.b = str;
        this.c = ngcVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        ngc ngcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                x29.p(eVar, 0, new v29(str, ngcVar, eVar));
                break;
            default:
                if (str == null) {
                    e31.b0(eVar).N(xd6.M0(2131745581, null), xd6.M0(2131751062, null)).j();
                    break;
                } else {
                    ngcVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ v29(e eVar, String str, ngc ngcVar) {
        this.d = eVar;
        this.b = str;
        this.c = ngcVar;
    }
}
