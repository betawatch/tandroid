// default package

import android.os.Bundle;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r5c b;

    public /* synthetic */ ir4(r5c r5cVar, byte b) {
        this.a = b;
        this.b = r5cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r5c r5cVar = this.b;
        switch (b) {
            case 0:
                if (r5cVar.getParentLayout() != null) {
                    r5cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", r5cVar.a);
                    bw1 bw1Var = new bw1(bundle);
                    bw1Var.Ia = true;
                    r5cVar.presentFragment(bw1Var);
                    break;
                }
                break;
            case 1:
                r5cVar.y0();
                r5cVar.C0();
                break;
            case 2:
                r5cVar.y0();
                break;
            case 3:
                r5cVar.S0(true);
                break;
            case 4:
                r5cVar.B0 = null;
                r5cVar.Z0(true, false);
                break;
            case 5:
                r5cVar.finishPreviewFragment();
                break;
            default:
                r5cVar.O.postOnAnimation(new ir4(r5cVar, (byte) 2));
                break;
        }
    }
}
