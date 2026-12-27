// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lye implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rye b;

    public /* synthetic */ lye(rye ryeVar, byte b) {
        this.a = b;
        this.b = ryeVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        rye ryeVar = this.b;
        switch (b) {
            case 0:
                ryeVar.p0((ege) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    p51 I = w51.b0(ryeVar).I(R.raw.contact_check, oo6.M0(2131742632, null), oo6.M0(2131742630, null));
                    I.j = 5000;
                    I.j();
                    ryeVar.a.j3.O(true);
                    break;
                } else {
                    w51.b0(ryeVar).f0(str, false);
                    break;
                }
            default:
                ryeVar.m0((Boolean) obj);
                break;
        }
    }
}
