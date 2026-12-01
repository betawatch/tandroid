// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ak6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk6 b;

    public /* synthetic */ ak6(bk6 bk6Var, byte b) {
        this.a = b;
        this.b = bk6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gl.d3(new ac6(this, (byte) 10));
                break;
            default:
                if (this.b.U != null) {
                    gl.d3(new ac6(this, (byte) 11));
                    break;
                }
                break;
        }
    }
}
