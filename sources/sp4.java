// default package

import android.os.Bundle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r3c b;

    public /* synthetic */ sp4(r3c r3cVar, byte b) {
        this.a = b;
        this.b = r3cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r3c r3cVar = this.b;
        switch (b) {
            case 0:
                if (r3cVar.getParentLayout() != null) {
                    r3cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", r3cVar.a);
                    cv1 cv1Var = new cv1(bundle);
                    cv1Var.Ia = true;
                    r3cVar.presentFragment(cv1Var);
                    break;
                }
                break;
            case 1:
                r3cVar.x0();
                r3cVar.B0();
                break;
            case 2:
                r3cVar.x0();
                break;
            case 3:
                r3cVar.R0(true);
                break;
            case 4:
                r3cVar.B0 = null;
                r3cVar.Y0(true, false);
                break;
            case 5:
                r3cVar.finishPreviewFragment();
                break;
            default:
                r3cVar.O.postOnAnimation(new sp4(r3cVar, (byte) 2));
                break;
        }
    }
}
