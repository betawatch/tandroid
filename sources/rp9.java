// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mq9 b;
    public final /* synthetic */ nm0 c;

    public /* synthetic */ rp9(mq9 mq9Var, nm0 nm0Var, byte b) {
        this.a = b;
        this.b = mq9Var;
        this.c = nm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nm0 nm0Var = this.c;
        mq9 mq9Var = this.b;
        switch (b) {
            case 0:
                View L1 = mq9Var.L1(nm0Var);
                if (L1 instanceof hu9) {
                    hu9 hu9Var = (hu9) L1;
                    hu9Var.A();
                    hu9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                mq9Var.i3(nm0Var);
                break;
            case 2:
                mq9Var.i3(nm0Var);
                break;
            case 3:
                mq9Var.j3(nm0Var);
                break;
            case 4:
                mq9Var.i3(nm0Var);
                break;
            default:
                mq9Var.i3(nm0Var);
                break;
        }
    }
}
