// default package

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj5 implements sf9, jj6 {
    public final /* synthetic */ gj5 a;

    public /* synthetic */ cj5(gj5 gj5Var) {
        this.a = gj5Var;
    }

    @Override // jj6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        gj5 gj5Var = this.a;
        Location location = gj5Var.T;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        gj5Var.S = messageMedia.address;
    }

    @Override // sf9
    public final void g(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof uwb;
        gj5 gj5Var = this.a;
        if (z) {
            if (!bm.K1(gj5Var)) {
                return;
            }
            nj6 nj6Var = new nj6(4);
            nj6Var.m0 = 0L;
            nj6Var.M0 = new cj5(gj5Var);
            gj5Var.presentFragment(nj6Var);
        }
        if (!(view instanceof wub) || gj5Var.O == 5) {
            return;
        }
        wub wubVar = (wub) view;
        j80 j80Var = new j80(gj5Var.getParentActivity(), null, new xl4((Object) gj5Var, (byte) 8), false, 1, gj5Var.getResourceProvider());
        j80Var.u(gj5Var.V);
        jo joVar = wubVar.c;
        float d = joVar.d();
        float height = wubVar.getHeight();
        float M = bm.M(12.0f);
        float max = Math.max(height, (M * 2.0f) + d);
        float height2 = joVar.getHeight() / 2.0f;
        if (hi6.a0) {
            float f3 = -M;
            float f4 = height / 2.0f;
            rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
        } else {
            float f5 = height / 2.0f;
            rectF = new RectF((joVar.getWidth() + M) - max, height2 - f5, joVar.getWidth() + M, height2 + f5);
        }
        gj5Var.showSimpleMenu(joVar, rectF, -bm.M(8.0f), bm.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) j80Var.b, true, null);
    }

    @Override // sf9
    public final boolean z(View view) {
        return false;
    }

    @Override // sf9
    public final void l(View view, float f, float f2) {
    }
}
