// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s62 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gfc b;

    public /* synthetic */ s62(gfc gfcVar, byte b) {
        this.a = b;
        this.b = gfcVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                gfcVar.a(new gj8((String) obj));
                break;
            case 1:
                vxc vxcVar = (vxc) obj;
                if (vxcVar != null) {
                    gfcVar.a(vxcVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                x55.m("disconnect session", str);
                gfcVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                gfcVar.a(Boolean.valueOf(z));
                break;
            case 4:
                gfcVar.a((TL_stars.StarGift) obj);
                break;
            default:
                gfcVar.a((Boolean) obj);
                break;
        }
    }
}
