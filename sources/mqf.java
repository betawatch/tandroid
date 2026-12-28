// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mqf implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sqf b;

    public /* synthetic */ mqf(sqf sqfVar, byte b) {
        this.a = b;
        this.b = sqfVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        sqf sqfVar = this.b;
        switch (b) {
            case 0:
                sqfVar.p0((d8f) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    n41 I = u41.b0(sqfVar).I(R.raw.contact_check, ki6.M0(2131742632, null), ki6.M0(2131742630, null));
                    I.j = 5000;
                    I.j();
                    sqfVar.a.j3.O(true);
                    break;
                } else {
                    u41.b0(sqfVar).f0(str, false);
                    break;
                }
            default:
                sqfVar.m0((Boolean) obj);
                break;
        }
    }
}
