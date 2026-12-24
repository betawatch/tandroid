// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class br0 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr0 b;

    public /* synthetic */ br0(kr0 kr0Var, byte b) {
        this.a = b;
        this.b = kr0Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        kr0 kr0Var = this.b;
        switch (b) {
            case 0:
                kr0Var.Y = (ak1) obj;
                break;
            default:
                cn.g3(new a30(kr0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 17));
                break;
        }
    }
}
