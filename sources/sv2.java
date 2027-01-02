// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sv2(o1 o1Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = o1Var;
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
                aw2 aw2Var = (aw2) ((o1) obj2).b;
                if (aw2Var.w != null && aw2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        aw2Var.l.C(aw2Var.W);
                    } else if (intValue == 1) {
                        aw2Var.l.n2(aw2Var.W);
                    } else if (intValue == 2) {
                        aw2Var.l.n2(null);
                    } else if (intValue == 3) {
                        aw2Var.l.v(aw2Var.W);
                    } else if (intValue == 4) {
                        aw2Var.l.W(aw2Var.W);
                    } else if (intValue == 5) {
                        ut6.e0(aw2Var.r).d(2, aw2Var.b0, aw2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    aw2Var.d();
                    break;
                }
                break;
            case 1:
                r71 r71Var = (r71) obj2;
                Runnable runnable = (Runnable) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, z ? "lastseen" : "readtime"));
                    r71Var.dismiss();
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
                jfa jfaVar = (jfa) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    jfaVar.a.h.p();
                }
                runnable4.run();
                break;
        }
    }

    public /* synthetic */ sv2(jfa jfaVar, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = jfaVar;
        this.b = z;
        this.d = runnable;
    }

    public /* synthetic */ sv2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
