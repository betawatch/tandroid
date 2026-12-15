// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s3d implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3d b;

    public /* synthetic */ s3d(x3d x3dVar, byte b) {
        this.a = b;
        this.b = x3dVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        x3d x3dVar = this.b;
        switch (b) {
            case 0:
                x3dVar.i0((xmc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    e41 I = m41.b0(x3dVar).I(R.raw.contact_check, hi6.M0(2131742741, null), hi6.M0(2131742739, null));
                    I.j = 5000;
                    I.j();
                    x3dVar.a.h3.O(true);
                    break;
                } else {
                    m41.b0(x3dVar).f0(str, false);
                    break;
                }
            default:
                x3dVar.f0((Boolean) obj);
                break;
        }
    }
}
