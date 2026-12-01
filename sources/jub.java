// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jub implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;

    public /* synthetic */ jub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.p1 = ((Float) obj).floatValue();
                svbVar.z0.invalidate();
                svbVar.W0();
                break;
            case 1:
                svbVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                svbVar.W1 = true;
                svbVar.l1(true);
                svbVar.V1 = false;
                break;
            default:
                svbVar.X0((kh1) obj);
                break;
        }
    }
}
