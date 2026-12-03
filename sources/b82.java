// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b82 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qic b;

    public /* synthetic */ b82(qic qicVar, byte b) {
        this.a = b;
        this.b = qicVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        qic qicVar = this.b;
        switch (b) {
            case 0:
                qicVar.a(new km8((String) obj));
                break;
            case 1:
                m1d m1dVar = (m1d) obj;
                if (m1dVar != null) {
                    qicVar.a(m1dVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                t85.m("disconnect session", str);
                qicVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                qicVar.a(Boolean.valueOf(z));
                break;
            case 4:
                qicVar.a((TL_stars.StarGift) obj);
                break;
            default:
                qicVar.a((Boolean) obj);
                break;
        }
    }
}
