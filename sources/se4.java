// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class se4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg b;

    public /* synthetic */ se4(tg tgVar, byte b) {
        this.a = b;
        this.b = tgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tg tgVar = this.b;
        switch (b) {
            case 0:
                ((bf4) tgVar.c).a(tgVar.b, -4, (ArrayList) tgVar.d);
                break;
            case 1:
                ((bf4) tgVar.c).a(tgVar.b, -3, (ArrayList) tgVar.d);
                break;
            default:
                ((bf4) tgVar.c).a(tgVar.b, -4, (ArrayList) tgVar.d);
                break;
        }
    }
}
