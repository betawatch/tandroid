// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q49 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ pic c;
    public final /* synthetic */ e d;

    public /* synthetic */ q49(String str, pic picVar, e eVar) {
        this.b = str;
        this.c = picVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        pic picVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                t49.p(eVar, 0, new q49(str, picVar, eVar));
                break;
            default:
                if (str == null) {
                    b41.b0(eVar).N(of6.M0(2131745576, null), of6.M0(2131751062, null)).j();
                    break;
                } else {
                    picVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ q49(e eVar, String str, pic picVar) {
        this.d = eVar;
        this.b = str;
        this.c = picVar;
    }
}
