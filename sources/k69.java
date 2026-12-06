// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class k69 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ mkc c;
    public final /* synthetic */ e d;

    public /* synthetic */ k69(String str, mkc mkcVar, e eVar) {
        this.b = str;
        this.c = mkcVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        mkc mkcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                m69.p(eVar, 0, new k69(str, mkcVar, eVar));
                break;
            default:
                if (str == null) {
                    h41.b0(eVar).N(fg6.M0(2131745534, null), fg6.M0(2131751063, null)).j();
                    break;
                } else {
                    mkcVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ k69(e eVar, String str, mkc mkcVar) {
        this.d = eVar;
        this.b = str;
        this.c = mkcVar;
    }
}
