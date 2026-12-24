// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t4a implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x4a b;

    public /* synthetic */ t4a(x4a x4aVar, byte b) {
        this.a = b;
        this.b = x4aVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        x4a x4aVar = this.b;
        switch (b) {
            case 0:
                w4a w4aVar = (w4a) obj;
                x4aVar.I = null;
                x4aVar.F = w4aVar;
                x4aVar.E = w4aVar != null;
                x4aVar.a();
                x4aVar.invalidate();
                gmb gmbVar = x4aVar.b;
                if (gmbVar != null) {
                    gmbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                w4a w4aVar2 = x4aVar.F;
                if (w4aVar2 != null || eVar == null) {
                    w4aVar2.c(eVar);
                    break;
                }
        }
    }
}
