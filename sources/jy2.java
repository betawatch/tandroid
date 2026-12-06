// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jy2(py2 py2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = py2Var;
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
                ty2 ty2Var = ((py2) obj2).a;
                if (ty2Var.w != null && ty2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        ty2Var.l.y(ty2Var.W);
                    } else if (intValue == 1) {
                        ty2Var.l.r(ty2Var.W);
                    } else if (intValue == 2) {
                        ty2Var.l.r(null);
                    } else if (intValue == 3) {
                        ty2Var.l.G(ty2Var.W);
                    } else if (intValue == 4) {
                        ty2Var.l.o(ty2Var.W);
                    } else if (intValue == 5) {
                        yw6.d0(ty2Var.r).d(2, ty2Var.b0, ty2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    ty2Var.d();
                    break;
                }
                break;
            case 1:
                u71 u71Var = (u71) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, z ? "lastseen" : "readtime"));
                    u71Var.dismiss();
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
                sg9 sg9Var = (sg9) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((oqa) sg9Var.b).J.p();
                }
                runnable4.run();
                break;
        }
    }

    public /* synthetic */ jy2(sg9 sg9Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = sg9Var;
        this.b = z;
        this.d = runnable;
    }

    public /* synthetic */ jy2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
