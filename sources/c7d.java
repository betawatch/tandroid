// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c7d implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h7d b;

    public /* synthetic */ c7d(h7d h7dVar, byte b) {
        this.a = b;
        this.b = h7dVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        h7d h7dVar = this.b;
        switch (b) {
            case 0:
                h7dVar.h0((cqc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    b41 I = j41.b0(h7dVar).I(R.raw.contact_check, wi6.M0(2131742660, null), wi6.M0(2131742658, null));
                    I.j = 5000;
                    I.j();
                    h7dVar.a.g3.O(true);
                    break;
                } else {
                    j41.b0(h7dVar).f0(str, false);
                    break;
                }
            default:
                h7dVar.e0((Boolean) obj);
                break;
        }
    }
}
