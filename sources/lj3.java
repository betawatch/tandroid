// default package

import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lj3 implements xw9, ar4 {
    public final /* synthetic */ dk3 a;

    public /* synthetic */ lj3(dk3 dk3Var) {
        this.a = dk3Var;
    }

    public final void a(ei4 ei4Var) {
        dk3 dk3Var = this.a;
        if (dk3Var.v3) {
            mj3 mj3Var = dk3Var.G0;
            if (mj3Var != null) {
                mj3Var.G0.remove(ei4Var);
                mj3 mj3Var2 = dk3Var.G0;
                String obj = dk3Var.n0.getSearchField().getText().toString();
                View currentView = mj3Var2.getCurrentView();
                boolean z = TextUtils.isEmpty(mj3Var2.Q0) ? true : !mj3Var2.k0;
                mj3Var2.Q0 = obj;
                mj3Var2.P(currentView, mj3Var2.getCurrentPosition(), obj, z);
            }
            dk3Var.D5(true, null, null, false, true);
            dk3Var.c0.a.l(dk3Var.b0.r);
        }
    }

    @Override // xw9
    public final void finish() {
        Point point = pm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override // xw9
    public final void j(float f) {
        Point point = pm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }

    @Override // xw9
    public final void m(fg3 fg3Var) {
        this.a.l5(fg3Var);
    }
}
