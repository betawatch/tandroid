// default package

import android.content.Context;
import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class re5 implements p79, me6 {
    public final /* synthetic */ ue5 a;

    public /* synthetic */ re5(ue5 ue5Var) {
        this.a = ue5Var;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // me6
    public final void d(fec fecVar, int i, boolean z, int i2, long j) {
        ue5 ue5Var = this.a;
        Location location = ue5Var.W;
        location.setLatitude(fecVar.geo.lat);
        location.setLongitude(fecVar.geo._long);
        ue5Var.V = fecVar.address;
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof tte;
        ue5 ue5Var = this.a;
        if (z) {
            if (!pm.L1(ue5Var)) {
                return;
            }
            qe6 qe6Var = new qe6(4);
            qe6Var.p0 = 0L;
            qe6Var.P0 = new re5(ue5Var);
            ue5Var.presentFragment(qe6Var);
        }
        if (!(view instanceof wre) || ue5Var.R == 5) {
            return;
        }
        wre wreVar = (wre) view;
        w80 w80Var = new w80((Context) ue5Var.getParentActivity(), (ol8) null, (v80) new se3((Object) ue5Var, (byte) 13), false, 1, ue5Var.getResourceProvider());
        w80Var.y(ue5Var.Y);
        xo xoVar = wreVar.c;
        float d = xoVar.d();
        float height = wreVar.getHeight();
        float M = pm.M(12.0f);
        float max = Math.max(height, (M * 2.0f) + d);
        float height2 = xoVar.getHeight() / 2.0f;
        if (md6.a0) {
            float f3 = -M;
            float f4 = height / 2.0f;
            rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
        } else {
            float f5 = height / 2.0f;
            rectF = new RectF((xoVar.getWidth() + M) - max, height2 - f5, xoVar.getWidth() + M, height2 + f5);
        }
        ue5Var.showSimpleMenu(xoVar, rectF, -pm.M(8.0f), pm.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) w80Var.b, true, null);
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
