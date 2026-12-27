// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cl b;
    public final /* synthetic */ df c;
    public final /* synthetic */ e d;

    public /* synthetic */ mg(cl clVar, df dfVar, e eVar, byte b) {
        this.a = b;
        this.b = clVar;
        this.c = dfVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        df dfVar = this.c;
        cl clVar = this.b;
        switch (b) {
            case 0:
                an.h3(new mg(clVar, dfVar, eVar, (byte) 1));
                break;
            default:
                dl.b0(clVar, dfVar, eVar);
                break;
        }
    }
}
