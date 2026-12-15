// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g82 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zmc b;

    public /* synthetic */ g82(zmc zmcVar, byte b) {
        this.a = b;
        this.b = zmcVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        zmc zmcVar = this.b;
        switch (b) {
            case 0:
                zmcVar.a(new zp8((String) obj));
                break;
            case 1:
                z5d z5dVar = (z5d) obj;
                if (z5dVar != null) {
                    zmcVar.a(z5dVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                fb5.m("disconnect session", str);
                zmcVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                zmcVar.a(Boolean.valueOf(z));
                break;
            case 4:
                zmcVar.a((TL_stars.StarGift) obj);
                break;
            default:
                zmcVar.a((Boolean) obj);
                break;
        }
    }
}
