// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jsb implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ stb b;

    public /* synthetic */ jsb(stb stbVar, byte b) {
        this.a = b;
        this.b = stbVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        stb stbVar = this.b;
        switch (b) {
            case 0:
                stbVar.p1 = ((Float) obj).floatValue();
                stbVar.z0.invalidate();
                stbVar.X0();
                break;
            case 1:
                stbVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                stbVar.W1 = true;
                stbVar.m1(true);
                stbVar.V1 = false;
                break;
            default:
                stbVar.Y0((wh1) obj);
                break;
        }
    }
}
