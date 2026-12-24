// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f13 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f13(l13 l13Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = l13Var;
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
                p13 p13Var = ((l13) obj2).a;
                if (p13Var.w != null && p13Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        p13Var.l.E(p13Var.W);
                    } else if (intValue == 1) {
                        p13Var.l.w(p13Var.W);
                    } else if (intValue == 2) {
                        p13Var.l.w(null);
                    } else if (intValue == 3) {
                        p13Var.l.K(p13Var.W);
                    } else if (intValue == 4) {
                        p13Var.l.t(p13Var.W);
                    } else if (intValue == 5) {
                        x57.e0(p13Var.r).d(2, p13Var.b0, p13Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    p13Var.d();
                    break;
                }
                break;
            case 1:
                t91 t91Var = (t91) obj2;
                Runnable runnable = (Runnable) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, z ? "lastseen" : "readtime"));
                    t91Var.dismiss();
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
                zp8 zp8Var = (zp8) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((a2b) zp8Var.b).h.p();
                }
                runnable4.run();
                break;
        }
    }

    public /* synthetic */ f13(zp8 zp8Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = zp8Var;
        this.b = z;
        this.d = runnable;
    }

    public /* synthetic */ f13(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
