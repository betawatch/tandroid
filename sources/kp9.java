// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mq9 b;
    public final /* synthetic */ nm0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ kp9(mq9 mq9Var, nm0 nm0Var, int i, byte b) {
        this.a = b;
        this.b = mq9Var;
        this.c = nm0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View L1;
        byte b = this.a;
        int i = this.d;
        nm0 nm0Var = this.c;
        mq9 mq9Var = this.b;
        switch (b) {
            case 0:
                L1 = nm0Var != null ? mq9Var.L1(nm0Var) : null;
                if (L1 instanceof hu9) {
                    hu9 hu9Var = (hu9) L1;
                    hu9Var.A();
                    hu9Var.getEditText().setSelection(Math.min(i, hu9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                L1 = nm0Var != null ? mq9Var.L1(nm0Var) : null;
                if (L1 instanceof hu9) {
                    hu9 hu9Var2 = (hu9) L1;
                    hu9Var2.A();
                    hu9Var2.getEditText().setSelection(Math.min(i, hu9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View L12 = mq9Var.L1(nm0Var);
                if (L12 instanceof hu9) {
                    hu9 hu9Var3 = (hu9) L12;
                    hu9Var3.A();
                    hu9Var3.getEditText().setSelection(Math.max(0, Math.min(i, hu9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View L13 = mq9Var.L1(nm0Var);
                if (L13 instanceof hu9) {
                    hu9 hu9Var4 = (hu9) L13;
                    hu9Var4.A();
                    hu9Var4.getEditText().setSelection(Math.max(0, Math.min(i, hu9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View L14 = mq9Var.L1(nm0Var);
                if (L14 instanceof hu9) {
                    hu9 hu9Var5 = (hu9) L14;
                    hu9Var5.A();
                    hu9Var5.getEditText().setSelection(Math.max(0, Math.min(i, hu9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View L15 = mq9Var.L1(nm0Var);
                if (L15 instanceof hu9) {
                    hu9 hu9Var6 = (hu9) L15;
                    hu9Var6.A();
                    hu9Var6.getEditText().setSelection(Math.max(0, Math.min(i, hu9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
