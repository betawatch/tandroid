// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u3d implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z3d b;

    public /* synthetic */ u3d(z3d z3dVar, byte b) {
        this.a = b;
        this.b = z3dVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        z3d z3dVar = this.b;
        switch (b) {
            case 0:
                z3dVar.i0((zmc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    e41 I = m41.b0(z3dVar).I(R.raw.contact_check, ii6.M0(2131742741, null), ii6.M0(2131742739, null));
                    I.j = 5000;
                    I.j();
                    z3dVar.a.h3.O(true);
                    break;
                } else {
                    m41.b0(z3dVar).f0(str, false);
                    break;
                }
            default:
                z3dVar.f0((Boolean) obj);
                break;
        }
    }
}
