// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g82 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xmc b;

    public /* synthetic */ g82(xmc xmcVar, byte b) {
        this.a = b;
        this.b = xmcVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        xmc xmcVar = this.b;
        switch (b) {
            case 0:
                xmcVar.a(new yp8((String) obj));
                break;
            case 1:
                x5d x5dVar = (x5d) obj;
                if (x5dVar != null) {
                    xmcVar.a(x5dVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                eb5.m("disconnect session", str);
                xmcVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                xmcVar.a(Boolean.valueOf(z));
                break;
            case 4:
                xmcVar.a((TL_stars.StarGift) obj);
                break;
            default:
                xmcVar.a((Boolean) obj);
                break;
        }
    }
}
