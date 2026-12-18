// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ded implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jed b;

    public /* synthetic */ ded(jed jedVar, byte b) {
        this.a = b;
        this.b = jedVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        jed jedVar = this.b;
        switch (b) {
            case 0:
                jedVar.o0((yvc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    w41 I = d51.b0(jedVar).I(R.raw.contact_check, on6.M0(2131742705, null), on6.M0(2131742703, null));
                    I.j = 5000;
                    I.j();
                    jedVar.a.k3.O(true);
                    break;
                } else {
                    d51.b0(jedVar).f0(str, false);
                    break;
                }
            default:
                jedVar.l0((Boolean) obj);
                break;
        }
    }
}
