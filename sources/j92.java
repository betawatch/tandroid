// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j92 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yvc b;

    public /* synthetic */ j92(yvc yvcVar, byte b) {
        this.a = b;
        this.b = yvcVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                yvcVar.a(new sw8((String) obj));
                break;
            case 1:
                jgd jgdVar = (jgd) obj;
                if (jgdVar != null) {
                    yvcVar.a(jgdVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                wf5.m("disconnect session", str);
                yvcVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                yvcVar.a(Boolean.valueOf(z));
                break;
            case 4:
                yvcVar.a((TL_stars.StarGift) obj);
                break;
            default:
                yvcVar.a((Boolean) obj);
                break;
        }
    }
}
