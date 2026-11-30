// default package

import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf4 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg4 b;

    public /* synthetic */ kf4(kg4 kg4Var, byte b) {
        this.a = b;
        this.b = kg4Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        kg4 kg4Var = this.b;
        switch (b) {
            case 0:
                kg4Var.finishFragment();
                break;
            case 1:
            case 3:
                kg4Var.q0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
            case 2:
            default:
                kg4Var.p0((TL_chatlists.TL_exportedChatlistInvite) obj);
                break;
        }
    }
}
