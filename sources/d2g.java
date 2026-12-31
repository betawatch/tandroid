// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class d2g implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j2g b;

    public /* synthetic */ d2g(j2g j2gVar, byte b) {
        this.a = b;
        this.b = j2gVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        j2g j2gVar = this.b;
        switch (b) {
            case 0:
                j2gVar.o0((yjf) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    c41 I = j41.b0(j2gVar).I(R.raw.contact_check, rf6.M0(2131742595, null), rf6.M0(2131742593, null));
                    I.j = 5000;
                    I.j();
                    j2gVar.a.j3.O(true);
                    break;
                } else {
                    j41.b0(j2gVar).g0(str, false);
                    break;
                }
            default:
                j2gVar.l0((Boolean) obj);
                break;
        }
    }
}
