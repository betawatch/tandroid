// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l89 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ zmc c;
    public final /* synthetic */ e d;

    public /* synthetic */ l89(String str, zmc zmcVar, e eVar) {
        this.b = str;
        this.c = zmcVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        zmc zmcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                n89.p(eVar, 0, new l89(str, zmcVar, eVar));
                break;
            default:
                if (str == null) {
                    m41.b0(eVar).N(ii6.M0(2131745501, null), ii6.M0(2131751064, null)).j();
                    break;
                } else {
                    zmcVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ l89(e eVar, String str, zmc zmcVar) {
        this.d = eVar;
        this.b = str;
        this.c = zmcVar;
    }
}
