// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ixc implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nxc b;

    public /* synthetic */ ixc(nxc nxcVar, byte b) {
        this.a = b;
        this.b = nxcVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        nxc nxcVar = this.b;
        switch (b) {
            case 0:
                nxcVar.g0((ngc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    w21 I = e31.b0(nxcVar).I(R.raw.contact_check, xd6.M0(2131742831, null), xd6.M0(2131742829, null));
                    I.j = 5000;
                    I.j();
                    nxcVar.a.g3.O(true);
                    break;
                } else {
                    e31.b0(nxcVar).f0(str, false);
                    break;
                }
            default:
                nxcVar.d0((Boolean) obj);
                break;
        }
    }
}
