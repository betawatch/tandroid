// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class lnd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mnd b;

    public /* synthetic */ lnd(mnd mndVar, byte b) {
        this.a = b;
        this.b = mndVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mnd mndVar = this.b;
        switch (b) {
            case 0:
                z zVar = mndVar.e;
                if (zVar != null) {
                    zVar.f(mndVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = mndVar.e;
                if (zVar2 != null) {
                    zVar2.f(mndVar.w);
                    break;
                }
                break;
        }
    }
}
