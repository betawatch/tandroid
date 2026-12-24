// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hu6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu6 b;

    public /* synthetic */ hu6(iu6 iu6Var, byte b) {
        this.a = b;
        this.b = iu6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cn.g3(new u46(this, (byte) 20));
                break;
            default:
                if (this.b.a0 != null) {
                    cn.g3(new u46(this, (byte) 21));
                    break;
                }
                break;
        }
    }
}
