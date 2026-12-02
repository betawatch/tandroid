// default package

import android.os.Bundle;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oq4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y4c b;

    public /* synthetic */ oq4(y4c y4cVar, byte b) {
        this.a = b;
        this.b = y4cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y4c y4cVar = this.b;
        switch (b) {
            case 0:
                if (y4cVar.getParentLayout() != null) {
                    y4cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", y4cVar.a);
                    ov1 ov1Var = new ov1(bundle);
                    ov1Var.Ia = true;
                    y4cVar.presentFragment(ov1Var);
                    break;
                }
                break;
            case 1:
                y4cVar.y0();
                y4cVar.C0();
                break;
            case 2:
                y4cVar.y0();
                break;
            case 3:
                y4cVar.S0(true);
                break;
            case 4:
                y4cVar.B0 = null;
                y4cVar.Z0(true, false);
                break;
            case 5:
                y4cVar.finishPreviewFragment();
                break;
            default:
                y4cVar.O.postOnAnimation(new oq4(y4cVar, (byte) 2));
                break;
        }
    }
}
