// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mq3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ hq3(mq3 mq3Var, String str, byte b) {
        this.a = b;
        this.b = mq3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        mq3 mq3Var = this.b;
        switch (b) {
            case 0:
                mq3Var.B(str);
                break;
            default:
                mq3Var.O = str;
                gp3 gp3Var = new gp3(yye.B0(yye.G0(str, null, null)), 0L, null, false);
                gp3Var.e = str;
                gp3Var.f = R.drawable.outline_ai_translate2;
                mq3Var.b(gp3Var);
                break;
        }
    }
}
