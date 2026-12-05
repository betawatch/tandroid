// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k5c b;

    public /* synthetic */ f5c(k5c k5cVar, byte b) {
        this.a = b;
        this.b = k5cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k5c k5cVar = this.b;
        switch (b) {
            case 0:
                new mr8((e) k5cVar, 11, false).show();
                break;
            default:
                k5cVar.e.requestFocus();
                pl.G3(k5cVar.e);
                break;
        }
    }
}
