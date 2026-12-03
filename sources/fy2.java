// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fy2(ly2 ly2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = ly2Var;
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
                py2 py2Var = ((ly2) obj2).a;
                if (py2Var.w != null && py2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        py2Var.l.z(py2Var.W);
                    } else if (intValue == 1) {
                        py2Var.l.r(py2Var.W);
                    } else if (intValue == 2) {
                        py2Var.l.r(null);
                    } else if (intValue == 3) {
                        py2Var.l.G(py2Var.W);
                    } else if (intValue == 4) {
                        py2Var.l.o(py2Var.W);
                    } else if (intValue == 5) {
                        iw6.d0(py2Var.r).d(2, py2Var.b0, py2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    py2Var.d();
                    break;
                }
                break;
            case 1:
                p71 p71Var = (p71) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, z ? "lastseen" : "readtime"));
                    p71Var.dismiss();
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
                yc9 yc9Var = (yc9) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((uoa) yc9Var.b).J.p();
                }
                runnable4.run();
                break;
        }
    }

    public /* synthetic */ fy2(yc9 yc9Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = yc9Var;
        this.b = z;
        this.d = runnable;
    }

    public /* synthetic */ fy2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
