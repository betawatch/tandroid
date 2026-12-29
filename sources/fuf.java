// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class fuf implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ luf b;

    public /* synthetic */ fuf(luf lufVar, byte b) {
        this.a = b;
        this.b = lufVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        luf lufVar = this.b;
        switch (b) {
            case 0:
                lufVar.p0((ubf) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    o41 I = v41.b0(lufVar).I(R.raw.contact_check, fj6.M0(2131742597, null), fj6.M0(2131742595, null));
                    I.j = 5000;
                    I.j();
                    lufVar.a.j3.O(true);
                    break;
                } else {
                    v41.b0(lufVar).f0(str, false);
                    break;
                }
            default:
                lufVar.m0((Boolean) obj);
                break;
        }
    }
}
