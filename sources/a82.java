// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class a82 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ubf b;

    public /* synthetic */ a82(ubf ubfVar, byte b) {
        this.a = b;
        this.b = ubfVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                ubfVar.a(new ir8((String) obj));
                break;
            case 1:
                kwf kwfVar = (kwf) obj;
                if (kwfVar != null) {
                    ubfVar.a(kwfVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                uc5.m("disconnect session", str);
                ubfVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                ubfVar.a(Boolean.valueOf(z));
                break;
            case 4:
                ubfVar.a((TL_stars.StarGift) obj);
                break;
            default:
                ubfVar.a((Boolean) obj);
                break;
        }
    }
}
