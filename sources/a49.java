// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a49 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ vhc c;
    public final /* synthetic */ e d;

    public /* synthetic */ a49(String str, vhc vhcVar, e eVar) {
        this.b = str;
        this.c = vhcVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        vhc vhcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                d49.p(eVar, 0, new a49(str, vhcVar, eVar));
                break;
            default:
                if (str == null) {
                    p31.b0(eVar).N(ue6.M0(2131745579, null), ue6.M0(2131751062, null)).j();
                    break;
                } else {
                    vhcVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ a49(e eVar, String str, vhc vhcVar) {
        this.d = eVar;
        this.b = str;
        this.c = vhcVar;
    }
}
