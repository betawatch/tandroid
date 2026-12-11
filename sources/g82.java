// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g82 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xkc b;

    public /* synthetic */ g82(xkc xkcVar, byte b) {
        this.a = b;
        this.b = xkcVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                xkcVar.a(new vo8((String) obj));
                break;
            case 1:
                u3d u3dVar = (u3d) obj;
                if (u3dVar != null) {
                    xkcVar.a(u3dVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                la5.m("disconnect session", str);
                xkcVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                xkcVar.a(Boolean.valueOf(z));
                break;
            case 4:
                xkcVar.a((TL_stars.StarGift) obj);
                break;
            default:
                xkcVar.a((Boolean) obj);
                break;
        }
    }
}
