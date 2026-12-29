// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class r99 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ ubf c;
    public final /* synthetic */ e d;

    public /* synthetic */ r99(String str, ubf ubfVar, e eVar) {
        this.b = str;
        this.c = ubfVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        ubf ubfVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                t99.p(eVar, 0, new r99(str, ubfVar, eVar));
                break;
            default:
                if (str == null) {
                    v41.b0(eVar).N(fj6.M0(2131745390, null), fj6.M0(2131751028, null)).j();
                    break;
                } else {
                    ubfVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ r99(e eVar, String str, ubf ubfVar) {
        this.d = eVar;
        this.b = str;
        this.c = ubfVar;
    }
}
