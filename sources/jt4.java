// default package

import android.os.Bundle;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xxe b;

    public /* synthetic */ jt4(xxe xxeVar, byte b) {
        this.a = b;
        this.b = xxeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xxe xxeVar = this.b;
        switch (b) {
            case 0:
                if (xxeVar.getParentLayout() != null) {
                    xxeVar.L = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", xxeVar.a);
                    yv1 yv1Var = new yv1(bundle);
                    yv1Var.Sa = true;
                    xxeVar.presentFragment(yv1Var);
                    break;
                }
                break;
            case 1:
                xxeVar.G0();
                xxeVar.K0();
                break;
            case 2:
                xxeVar.G0();
                break;
            case 3:
                xxeVar.a1(true);
                break;
            case 4:
                xxeVar.E0 = null;
                xxeVar.h1(true, false);
                break;
            case 5:
                xxeVar.finishPreviewFragment();
                break;
            default:
                xxeVar.R.postOnAnimation(new jt4(xxeVar, (byte) 2));
                break;
        }
    }
}
