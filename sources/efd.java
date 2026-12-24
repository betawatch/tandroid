// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class efd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ffd b;

    public /* synthetic */ efd(ffd ffdVar, byte b) {
        this.a = b;
        this.b = ffdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ffd ffdVar = this.b;
        switch (b) {
            case 0:
                z zVar = ffdVar.e;
                if (zVar != null) {
                    zVar.f(ffdVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = ffdVar.e;
                if (zVar2 != null) {
                    zVar2.f(ffdVar.w);
                    break;
                }
                break;
        }
    }
}
