// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class e1d implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j1d b;

    public /* synthetic */ e1d(j1d j1dVar, byte b) {
        this.a = b;
        this.b = j1dVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        j1d j1dVar = this.b;
        switch (b) {
            case 0:
                j1dVar.h0((mkc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    z31 I = h41.b0(j1dVar).I(R.raw.contact_check, fg6.M0(2131742781, null), fg6.M0(2131742779, null));
                    I.j = 5000;
                    I.j();
                    j1dVar.a.h3.O(true);
                    break;
                } else {
                    h41.b0(j1dVar).f0(str, false);
                    break;
                }
            default:
                j1dVar.e0((Boolean) obj);
                break;
        }
    }
}
