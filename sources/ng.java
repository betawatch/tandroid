// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl b;
    public final /* synthetic */ ef c;
    public final /* synthetic */ e d;

    public /* synthetic */ ng(dl dlVar, ef efVar, e eVar, byte b) {
        this.a = b;
        this.b = dlVar;
        this.c = efVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        ef efVar = this.c;
        dl dlVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new ng(dlVar, efVar, eVar, (byte) 1));
                break;
            default:
                el.b0(dlVar, efVar, eVar);
                break;
        }
    }
}
