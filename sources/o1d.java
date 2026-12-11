// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class o1d implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t1d b;

    public /* synthetic */ o1d(t1d t1dVar, byte b) {
        this.a = b;
        this.b = t1dVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        t1d t1dVar = this.b;
        switch (b) {
            case 0:
                t1dVar.i0((xkc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    e41 I = m41.b0(t1dVar).I(R.raw.contact_check, jh6.M0(2131742758, null), jh6.M0(2131742756, null));
                    I.j = 5000;
                    I.j();
                    t1dVar.a.h3.O(true);
                    break;
                } else {
                    m41.b0(t1dVar).f0(str, false);
                    break;
                }
            default:
                t1dVar.f0((Boolean) obj);
                break;
        }
    }
}
