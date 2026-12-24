// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b82 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cqc b;

    public /* synthetic */ b82(cqc cqcVar, byte b) {
        this.a = b;
        this.b = cqcVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        cqc cqcVar = this.b;
        switch (b) {
            case 0:
                cqcVar.a(new rr8((String) obj));
                break;
            case 1:
                i9d i9dVar = (i9d) obj;
                if (i9dVar != null) {
                    cqcVar.a(i9dVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                pb5.m("disconnect session", str);
                cqcVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                cqcVar.a(Boolean.valueOf(z));
                break;
            case 4:
                cqcVar.a((TL_stars.StarGift) obj);
                break;
            default:
                cqcVar.a((Boolean) obj);
                break;
        }
    }
}
