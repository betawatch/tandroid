// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg4 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh4 b;

    public /* synthetic */ mg4(mh4 mh4Var, byte b) {
        this.a = b;
        this.b = mh4Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        mh4 mh4Var = this.b;
        switch (b) {
            case 0:
                mh4Var.finishFragment();
                break;
            case 1:
            case 3:
                mh4Var.r0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                mh4Var.q0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
