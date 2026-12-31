// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ffb {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ hfb b;
    public final Object c;
    public final r9c d;
    public Object e;

    public ffb(hfb hfbVar, eac eacVar) {
        this.b = hfbVar;
        this.d = eacVar;
        a6g a6gVar = new a6g();
        a6gVar.c = eacVar.emoji;
        a6gVar.d = (float) eacVar.temperature_c;
        gfb gfbVar = new gfb(this, a.b, pm.p);
        this.c = gfbVar;
        gfbVar.setMaxWidth(pm.q.x);
        gfbVar.setIsVideo(false);
        gfbVar.d(zhf.w0, a6gVar.c);
        gfbVar.setText(a6gVar.a());
        gfbVar.e(3, eacVar.color);
        gfbVar.f();
    }

    public final void a(boolean z) {
        switch (this.a) {
            case 0:
                ((l89) this.e).b(z);
                break;
            default:
                gfb gfbVar = (gfb) this.c;
                if (!z) {
                    gfbVar.O = false;
                    gfbVar.r.J();
                    gfbVar.s.J();
                    break;
                } else {
                    gfbVar.O = true;
                    if (!gfbVar.P) {
                        gfbVar.r.H();
                        break;
                    } else {
                        gfbVar.s.H();
                        break;
                    }
                }
        }
    }

    public ffb(hfb hfbVar, bac bacVar) {
        this.b = hfbVar;
        vcb vcbVar = new vcb(null);
        this.c = vcbVar;
        l89 l89Var = new l89(null);
        this.e = l89Var;
        this.d = bacVar;
        if (bacVar.flipped) {
            vcbVar.b(true, false);
        }
        if (bacVar.dark) {
            vcbVar.a();
        }
        l89Var.i = true;
        l89Var.e(p99.e(bacVar.reaction));
    }
}
