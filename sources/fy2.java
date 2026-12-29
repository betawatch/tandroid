// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                oy2 oy2Var = ((ly2) obj2).a;
                if (oy2Var.w != null && oy2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        oy2Var.l.E0(oy2Var.W);
                    } else if (intValue == 1) {
                        oy2Var.l.f0(oy2Var.W);
                    } else if (intValue == 2) {
                        oy2Var.l.f0(null);
                    } else if (intValue == 3) {
                        oy2Var.l.h1(oy2Var.W);
                    } else if (intValue == 4) {
                        oy2Var.l.I(oy2Var.W);
                    } else if (intValue == 5) {
                        zz6.e0(oy2Var.r).d(2, oy2Var.b0, oy2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    oy2Var.d();
                    break;
                }
                break;
            case 1:
                j81 j81Var = (j81) obj2;
                Runnable runnable = (Runnable) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, z ? "lastseen" : "readtime"));
                    j81Var.dismiss();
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
                mqa mqaVar = (mqa) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    mqaVar.a.h.p();
                }
                runnable4.run();
                break;
        }
    }

    public /* synthetic */ fy2(mqa mqaVar, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = mqaVar;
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
