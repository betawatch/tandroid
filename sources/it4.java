// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class it4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uue b;

    public /* synthetic */ it4(uue uueVar, byte b) {
        this.a = b;
        this.b = uueVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uue uueVar = this.b;
        switch (b) {
            case 0:
                if (uueVar.getParentLayout() != null) {
                    uueVar.L = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", uueVar.a);
                    yv1 yv1Var = new yv1(bundle);
                    yv1Var.Sa = true;
                    uueVar.presentFragment(yv1Var);
                    break;
                }
                break;
            case 1:
                uueVar.G0();
                uueVar.K0();
                break;
            case 2:
                uueVar.G0();
                break;
            case 3:
                uueVar.a1(true);
                break;
            case 4:
                uueVar.E0 = null;
                uueVar.h1(true, false);
                break;
            case 5:
                uueVar.finishPreviewFragment();
                break;
            default:
                uueVar.R.postOnAnimation(new it4(uueVar, (byte) 2));
                break;
        }
    }
}
