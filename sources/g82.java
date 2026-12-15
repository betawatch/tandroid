// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g82 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qmc b;

    public /* synthetic */ g82(qmc qmcVar, byte b) {
        this.a = b;
        this.b = qmcVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                qmcVar.a(new vp8((String) obj));
                break;
            case 1:
                n5d n5dVar = (n5d) obj;
                if (n5dVar != null) {
                    qmcVar.a(n5dVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                cb5.m("disconnect session", str);
                qmcVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                qmcVar.a(Boolean.valueOf(z));
                break;
            case 4:
                qmcVar.a((TL_stars.StarGift) obj);
                break;
            default:
                qmcVar.a((Boolean) obj);
                break;
        }
    }
}
