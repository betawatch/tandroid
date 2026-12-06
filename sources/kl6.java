// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kl6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ll6 b;

    public /* synthetic */ kl6(ll6 ll6Var, byte b) {
        this.a = b;
        this.b = ll6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ul.e3(new pa6(this, (byte) 12));
                break;
            default:
                if (this.b.U != null) {
                    ul.e3(new pa6(this, (byte) 13));
                    break;
                }
                break;
        }
    }
}
