// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i3d implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n3d b;

    public /* synthetic */ i3d(n3d n3dVar, byte b) {
        this.a = b;
        this.b = n3dVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        n3d n3dVar = this.b;
        switch (b) {
            case 0:
                n3dVar.i0((qmc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    e41 I = m41.b0(n3dVar).I(R.raw.contact_check, fi6.M0(2131742741, null), fi6.M0(2131742739, null));
                    I.j = 5000;
                    I.j();
                    n3dVar.a.h3.O(true);
                    break;
                } else {
                    m41.b0(n3dVar).f0(str, false);
                    break;
                }
            default:
                n3dVar.f0((Boolean) obj);
                break;
        }
    }
}
