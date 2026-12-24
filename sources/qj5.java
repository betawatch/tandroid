// default package

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qj5 implements qh9, yj6 {
    public final /* synthetic */ uj5 a;

    public /* synthetic */ qj5(uj5 uj5Var) {
        this.a = uj5Var;
    }

    @Override // yj6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        uj5 uj5Var = this.a;
        Location location = uj5Var.T;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        uj5Var.S = messageMedia.address;
    }

    @Override // qh9
    public final void f(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof fzb;
        uj5 uj5Var = this.a;
        if (z) {
            if (!bm.L1(uj5Var)) {
                return;
            }
            ck6 ck6Var = new ck6(4);
            ck6Var.m0 = 0L;
            ck6Var.M0 = new qj5(uj5Var);
            uj5Var.presentFragment(ck6Var);
        }
        if (!(view instanceof gxb) || uj5Var.O == 5) {
            return;
        }
        gxb gxbVar = (gxb) view;
        j80 j80Var = new j80(uj5Var.getParentActivity(), null, new gm3((Object) uj5Var, (byte) 11), false, 1, uj5Var.getResourceProvider());
        j80Var.u(uj5Var.V);
        jo joVar = gxbVar.c;
        float d = joVar.d();
        float height = gxbVar.getHeight();
        float M = bm.M(12.0f);
        float max = Math.max(height, (M * 2.0f) + d);
        float height2 = joVar.getHeight() / 2.0f;
        if (wi6.a0) {
            float f3 = -M;
            float f4 = height / 2.0f;
            rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
        } else {
            float f5 = height / 2.0f;
            rectF = new RectF((joVar.getWidth() + M) - max, height2 - f5, joVar.getWidth() + M, height2 + f5);
        }
        uj5Var.showSimpleMenu(joVar, rectF, -bm.M(8.0f), bm.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) j80Var.b, true, null);
    }

    @Override // qh9
    public final boolean v(View view) {
        return false;
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
    }
}
