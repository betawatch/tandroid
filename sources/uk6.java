// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class uk6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk6 b;

    public /* synthetic */ uk6(vk6 vk6Var, byte b) {
        this.a = b;
        this.b = vk6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ol.d3(new qc6(this, (byte) 11));
                break;
            default:
                if (this.b.U != null) {
                    ol.d3(new qc6(this, (byte) 12));
                    break;
                }
                break;
        }
    }
}
