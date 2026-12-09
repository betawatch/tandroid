// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j82 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ glc b;

    public /* synthetic */ j82(glc glcVar, byte b) {
        this.a = b;
        this.b = glcVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        glc glcVar = this.b;
        switch (b) {
            case 0:
                glcVar.a(new fp8((String) obj));
                break;
            case 1:
                e4d e4dVar = (e4d) obj;
                if (e4dVar != null) {
                    glcVar.a(e4dVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                ma5.m("disconnect session", str);
                glcVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                glcVar.a(Boolean.valueOf(z));
                break;
            case 4:
                glcVar.a((TL_stars.StarGift) obj);
                break;
            default:
                glcVar.a((Boolean) obj);
                break;
        }
    }
}
