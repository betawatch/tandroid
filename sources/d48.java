// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d48 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e48 b;

    public /* synthetic */ d48(e48 e48Var, byte b) {
        this.a = b;
        this.b = e48Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pm.h3(new xp7(this, (byte) 16));
                break;
            default:
                e48 e48Var = this.b;
                if (e48Var.w != null) {
                    double currentTimeMillis = System.currentTimeMillis();
                    e48Var.H = (int) (e48Var.H - (currentTimeMillis - e48Var.J));
                    e48Var.J = currentTimeMillis;
                    pm.h3(new xp7(this, (byte) 17));
                    break;
                }
                break;
        }
    }
}
