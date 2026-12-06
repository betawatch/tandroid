// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class b1a implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f1a b;

    public /* synthetic */ b1a(f1a f1aVar, byte b) {
        this.a = b;
        this.b = f1aVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        f1a f1aVar = this.b;
        switch (b) {
            case 0:
                e1a e1aVar = (e1a) obj;
                f1aVar.I = null;
                f1aVar.F = e1aVar;
                f1aVar.E = e1aVar != null;
                f1aVar.a();
                f1aVar.invalidate();
                thb thbVar = f1aVar.b;
                if (thbVar != null) {
                    thbVar.run();
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                e1a e1aVar2 = f1aVar.F;
                if (e1aVar2 != null || eVar == null) {
                    e1aVar2.c(eVar);
                    break;
                }
        }
    }
}
