// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qw2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qw2(ww2 ww2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = ww2Var;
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
                zw2 zw2Var = ((ww2) obj2).a;
                if (zw2Var.w != null && zw2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        zw2Var.l.C0(zw2Var.W);
                    } else if (intValue == 1) {
                        zw2Var.l.g0(zw2Var.W);
                    } else if (intValue == 2) {
                        zw2Var.l.g0(null);
                    } else if (intValue == 3) {
                        zw2Var.l.b1(zw2Var.W);
                    } else if (intValue == 4) {
                        zw2Var.l.L(zw2Var.W);
                    } else if (intValue == 5) {
                        cw6.e0(zw2Var.r).d(2, zw2Var.b0, zw2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    zw2Var.d();
                    break;
                }
                break;
            case 1:
                x71 x71Var = (x71) obj2;
                Runnable runnable = (Runnable) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, z ? "lastseen" : "readtime"));
                    x71Var.dismiss();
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
                zja zjaVar = (zja) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    zjaVar.a.h.p();
                }
                runnable4.run();
                break;
        }
    }

    public /* synthetic */ qw2(zja zjaVar, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = zjaVar;
        this.b = z;
        this.d = runnable;
    }

    public /* synthetic */ qw2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
