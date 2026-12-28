// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class re4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg b;

    public /* synthetic */ re4(tg tgVar, byte b) {
        this.a = b;
        this.b = tgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tg tgVar = this.b;
        switch (b) {
            case 0:
                ((af4) tgVar.c).a(tgVar.b, -4, (ArrayList) tgVar.d);
                break;
            case 1:
                ((af4) tgVar.c).a(tgVar.b, -3, (ArrayList) tgVar.d);
                break;
            default:
                ((af4) tgVar.c).a(tgVar.b, -4, (ArrayList) tgVar.d);
                break;
        }
    }
}
