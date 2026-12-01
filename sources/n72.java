// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n72 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ shc b;

    public /* synthetic */ n72(shc shcVar, byte b) {
        this.a = b;
        this.b = shcVar;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                shcVar.a(new tl8((String) obj));
                break;
            case 1:
                q0d q0dVar = (q0d) obj;
                if (q0dVar != null) {
                    shcVar.a(q0dVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                y75.m("disconnect session", str);
                shcVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                shcVar.a(Boolean.valueOf(z));
                break;
            case 4:
                shcVar.a((TL_stars.StarGift) obj);
                break;
            default:
                shcVar.a((Boolean) obj);
                break;
        }
    }
}
