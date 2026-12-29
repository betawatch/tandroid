// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class dg4 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ dg4(pg4 pg4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = pg4Var;
        this.c = z;
        this.f = str;
        this.b = j;
        this.d = j2;
        this.h = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pg4 pg4Var = (pg4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                ii4 ii4Var = z ? (ii4) pg4Var.n.get(str) : (ii4) pg4Var.h.get(str);
                if (ii4Var != null) {
                    Utilities.d.b(new p50((Object) ii4Var, (Object) f, j2, j, (byte) 3));
                    break;
                } else if (j2 != 0) {
                    pg4Var.y.put(str, Long.valueOf(j2));
                    break;
                }
                break;
            default:
                xfb xfbVar = (xfb) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                flc flcVar = (flc) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                xfbVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    flcVar = xfbVar.x(j4);
                }
                if (flcVar != null) {
                    byte b = 0;
                    if (tLObject instanceof okd) {
                        okd okdVar = (okd) tLObject;
                        for (int i = 0; i < okdVar.stories.size(); i++) {
                            for (int i2 = 0; i2 < flcVar.stories.size(); i2++) {
                                if (flcVar.stories.get(i2).id == okdVar.stories.get(i).id) {
                                    flcVar.stories.set(i2, okdVar.stories.get(i));
                                    xfbVar.Y(j4, okdVar.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            igb igbVar = xfbVar.k;
                            igbVar.b.a.b(new hgb(igbVar, flcVar, b));
                        }
                    }
                    ex7.f(xfbVar.a).k(ex7.E5, new Object[0]);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dg4(xfb xfbVar, long j, boolean z, flc flcVar, long j2, TLObject tLObject) {
        this.e = xfbVar;
        this.b = j;
        this.c = z;
        this.f = flcVar;
        this.d = j2;
        this.h = tLObject;
    }
}
