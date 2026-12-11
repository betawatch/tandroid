// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class n1a implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r1a b;

    public /* synthetic */ n1a(r1a r1aVar, byte b) {
        this.a = b;
        this.b = r1aVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        r1a r1aVar = this.b;
        switch (b) {
            case 0:
                q1a q1aVar = (q1a) obj;
                r1aVar.I = null;
                r1aVar.F = q1aVar;
                r1aVar.E = q1aVar != null;
                r1aVar.a();
                r1aVar.invalidate();
                jib jibVar = r1aVar.b;
                if (jibVar != null) {
                    jibVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                q1a q1aVar2 = r1aVar.F;
                if (q1aVar2 != null || eVar == null) {
                    q1aVar2.c(eVar);
                    break;
                }
        }
    }
}
