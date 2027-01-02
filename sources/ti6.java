// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ti6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui6 b;

    public /* synthetic */ ti6(ui6 ui6Var, byte b) {
        this.a = b;
        this.b = ui6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pm.h3(new rw5(this, (byte) 20));
                break;
            default:
                if (this.b.a0 != null) {
                    pm.h3(new rw5(this, (byte) 21));
                    break;
                }
                break;
        }
    }
}
