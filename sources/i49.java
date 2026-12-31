// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i49 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ yjf c;
    public final /* synthetic */ e d;

    public /* synthetic */ i49(String str, yjf yjfVar, e eVar) {
        this.b = str;
        this.c = yjfVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        yjf yjfVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                l49.p(eVar, 0, new i49(str, yjfVar, eVar));
                break;
            default:
                if (str == null) {
                    j41.b0(eVar).N(rf6.M0(2131745390, null), rf6.M0(2131751028, null)).j();
                    break;
                } else {
                    yjfVar.a(str);
                    break;
                }
        }
    }

    public /* synthetic */ i49(e eVar, String str, yjf yjfVar) {
        this.d = eVar;
        this.b = str;
        this.c = yjfVar;
    }
}
