// default package

import android.os.Bundle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u3e b;

    public /* synthetic */ hx4(u3e u3eVar, byte b) {
        this.a = b;
        this.b = u3eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u3e u3eVar = this.b;
        switch (b) {
            case 0:
                if (u3eVar.getParentLayout() != null) {
                    u3eVar.L = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", u3eVar.a);
                    rx1 rx1Var = new rx1(bundle);
                    rx1Var.Sa = true;
                    u3eVar.presentFragment(rx1Var);
                    break;
                }
                break;
            case 1:
                u3eVar.G0();
                u3eVar.K0();
                break;
            case 2:
                u3eVar.G0();
                break;
            case 3:
                u3eVar.a1(true);
                break;
            case 4:
                u3eVar.E0 = null;
                u3eVar.h1(true, false);
                break;
            case 5:
                u3eVar.finishPreviewFragment();
                break;
            default:
                u3eVar.R.postOnAnimation(new hx4(u3eVar, (byte) 2));
                break;
        }
    }
}
