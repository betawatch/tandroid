// default package

import android.os.Bundle;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jr4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r5c b;

    public /* synthetic */ jr4(r5c r5cVar, byte b) {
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
                    cw1 cw1Var = new cw1(bundle);
                    cw1Var.Ia = true;
                    r5cVar.presentFragment(cw1Var);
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
                r5cVar.O.postOnAnimation(new jr4(r5cVar, (byte) 2));
                break;
        }
    }
}
