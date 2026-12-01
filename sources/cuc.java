// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cuc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ guc b;

    public /* synthetic */ cuc(guc gucVar, byte b) {
        this.a = b;
        this.b = gucVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        guc gucVar = this.b;
        switch (b) {
            case 0:
                rl1 rl1Var = gucVar.a;
                if (rl1Var.getParent() instanceof View) {
                    ((View) rl1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                gucVar.p();
                break;
        }
    }
}
