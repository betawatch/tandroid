// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oy2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oy2(uy2 uy2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = uy2Var;
        this.d = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                yy2 yy2Var = ((uy2) obj2).a;
                if (yy2Var.w != null && yy2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        yy2Var.l.z(yy2Var.W);
                    } else if (intValue == 1) {
                        yy2Var.l.r(yy2Var.W);
                    } else if (intValue == 2) {
                        yy2Var.l.r(null);
                    } else if (intValue == 3) {
                        yy2Var.l.G(yy2Var.W);
                    } else if (intValue == 4) {
                        yy2Var.l.o(yy2Var.W);
                    } else if (intValue == 5) {
                        dy6.d0(yy2Var.r).d(2, yy2Var.b0, yy2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    yy2Var.d();
                    break;
                }
                break;
            case 1:
                z71 z71Var = (z71) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, z ? "lastseen" : "readtime"));
                    z71Var.dismiss();
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 2:
                Runnable runnable2 = (Runnable) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (!z) {
                    runnable2 = runnable3;
                }
                runnable2.run();
                break;
            default:
                dk9 dk9Var = (dk9) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((kra) dk9Var.b).J.p();
                }
                runnable4.run();
                break;
        }
    }

    public /* synthetic */ oy2(dk9 dk9Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = dk9Var;
        this.b = z;
        this.d = runnable;
    }

    public /* synthetic */ oy2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
