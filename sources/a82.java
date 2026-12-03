// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a82 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pic b;

    public /* synthetic */ a82(pic picVar, byte b) {
        this.a = b;
        this.b = picVar;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        pic picVar = this.b;
        switch (b) {
            case 0:
                picVar.a(new jm8((String) obj));
                break;
            case 1:
                l1d l1dVar = (l1d) obj;
                if (l1dVar != null) {
                    picVar.a(l1dVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                r85.m("disconnect session", str);
                picVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                picVar.a(Boolean.valueOf(z));
                break;
            case 4:
                picVar.a((TL_stars.StarGift) obj);
                break;
            default:
                picVar.a((Boolean) obj);
                break;
        }
    }
}
