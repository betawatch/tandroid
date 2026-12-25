// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ifd implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pfd b;

    public /* synthetic */ ifd(pfd pfdVar, byte b) {
        this.a = b;
        this.b = pfdVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        pfd pfdVar = this.b;
        switch (b) {
            case 0:
                pfdVar.o0((cxc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    u51 I = b61.b0(pfdVar).I(R.raw.contact_check, uo6.M0(2131742632, null), uo6.M0(2131742630, null));
                    I.j = 5000;
                    I.j();
                    pfdVar.a.j3.O(true);
                    break;
                } else {
                    b61.b0(pfdVar).f0(str, false);
                    break;
                }
            default:
                pfdVar.l0((Boolean) obj);
                break;
        }
    }
}
