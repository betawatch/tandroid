// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class f82 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mkc b;

    public /* synthetic */ f82(mkc mkcVar, byte b) {
        this.a = b;
        this.b = mkcVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        mkc mkcVar = this.b;
        switch (b) {
            case 0:
                mkcVar.a(new yn8((String) obj));
                break;
            case 1:
                j3d j3dVar = (j3d) obj;
                if (j3dVar != null) {
                    mkcVar.a(j3dVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                h95.m("disconnect session", str);
                mkcVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                mkcVar.a(Boolean.valueOf(z));
                break;
            case 4:
                mkcVar.a((TL_stars.StarGift) obj);
                break;
            default:
                mkcVar.a((Boolean) obj);
                break;
        }
    }
}
