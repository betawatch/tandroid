// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lub implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uvb b;

    public /* synthetic */ lub(uvb uvbVar, byte b) {
        this.a = b;
        this.b = uvbVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        uvb uvbVar = this.b;
        switch (b) {
            case 0:
                uvbVar.p1 = ((Float) obj).floatValue();
                uvbVar.z0.invalidate();
                uvbVar.X0();
                break;
            case 1:
                uvbVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                uvbVar.W1 = true;
                uvbVar.m1(true);
                uvbVar.V1 = false;
                break;
            default:
                uvbVar.Y0((kh1) obj);
                break;
        }
    }
}
