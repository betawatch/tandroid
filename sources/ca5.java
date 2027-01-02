// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ca5 extends p89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vb5 b;

    public /* synthetic */ ca5(vb5 vb5Var, byte b) {
        this.a = b;
        this.b = vb5Var;
    }

    @Override // p89
    public final void a(RecyclerView recyclerView, int i) {
        k79 k79Var;
        switch (this.a) {
            case 2:
                vb5 vb5Var = this.b;
                mx mxVar = vb5Var.I1;
                if (i != 0) {
                    zh5 zh5Var = vb5Var.e2;
                    if (zh5Var != null) {
                        zh5Var.a();
                    }
                    zh5 zh5Var2 = vb5Var.f2;
                    if (zh5Var2 != null) {
                        zh5Var2.a();
                        break;
                    }
                } else {
                    float M = vb5Var.r2 - pm.M(74.0f);
                    mxVar.getChildAt(0);
                    if (M + vb5Var.u0 < a.getCurrentActionBarHeight() && mxVar.canScrollVertically(1) && (k79Var = (k79) mxVar.N(0)) != null) {
                        View view = k79Var.a;
                        if (view.getTop() > 0) {
                            mxVar.C0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jc2 jc2Var;
        byte b = this.a;
        vb5 vb5Var = this.b;
        switch (b) {
            case 0:
                vb5Var.b.invalidate();
                break;
            case 1:
                vb5Var.b.invalidate();
                vb5Var.S3.invalidate();
                break;
            default:
                if (vb5Var.I1.getChildCount() > 0 && (jc2Var = vb5Var.S2) != null) {
                    if (!jc2Var.u && !jc2Var.t && vb5Var.Q1.M0() > vb5Var.H1.J - 5) {
                        vb5Var.S2.l(false);
                    }
                    vb5Var.B1();
                    vb5Var.b.invalidate();
                    break;
                }
                break;
        }
    }
}
