// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dy2(jy2 jy2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = jy2Var;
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
                my2 my2Var = ((jy2) obj2).a;
                if (my2Var.w != null && my2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        my2Var.l.E0(my2Var.W);
                    } else if (intValue == 1) {
                        my2Var.l.g0(my2Var.W);
                    } else if (intValue == 2) {
                        my2Var.l.g0(null);
                    } else if (intValue == 3) {
                        my2Var.l.h1(my2Var.W);
                    } else if (intValue == 4) {
                        my2Var.l.M(my2Var.W);
                    } else if (intValue == 5) {
                        sy6.e0(my2Var.r).d(2, my2Var.b0, my2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    my2Var.d();
                    break;
                }
                break;
            case 1:
                i81 i81Var = (i81) obj2;
                Runnable runnable = (Runnable) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, z ? "lastseen" : "readtime"));
                    i81Var.dismiss();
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
                toa toaVar = (toa) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    toaVar.a.h.p();
                }
                runnable4.run();
                break;
        }
    }

    public /* synthetic */ dy2(toa toaVar, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = toaVar;
        this.b = z;
        this.d = runnable;
    }

    public /* synthetic */ dy2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
