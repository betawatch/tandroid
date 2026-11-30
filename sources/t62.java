// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t62 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ngc b;

    public /* synthetic */ t62(ngc ngcVar, byte b) {
        this.a = b;
        this.b = ngcVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                ngcVar.a(new pk8((String) obj));
                break;
            case 1:
                nzc nzcVar = (nzc) obj;
                if (nzcVar != null) {
                    ngcVar.a(nzcVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                a75.m("disconnect session", str);
                ngcVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                ngcVar.a(Boolean.valueOf(z));
                break;
            case 4:
                ngcVar.a((TL_stars.StarGift) obj);
                break;
            default:
                ngcVar.a((Boolean) obj);
                break;
        }
    }
}
