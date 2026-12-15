// default package

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj5 implements tf9, kj6 {
    public final /* synthetic */ hj5 a;

    public /* synthetic */ dj5(hj5 hj5Var) {
        this.a = hj5Var;
    }

    @Override // kj6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        hj5 hj5Var = this.a;
        Location location = hj5Var.T;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        hj5Var.S = messageMedia.address;
    }

    @Override // tf9
    public final void g(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof wwb;
        hj5 hj5Var = this.a;
        if (z) {
            if (!bm.K1(hj5Var)) {
                return;
            }
            oj6 oj6Var = new oj6(4);
            oj6Var.m0 = 0L;
            oj6Var.M0 = new dj5(hj5Var);
            hj5Var.presentFragment(oj6Var);
        }
        if (!(view instanceof yub) || hj5Var.O == 5) {
            return;
        }
        yub yubVar = (yub) view;
        j80 j80Var = new j80(hj5Var.getParentActivity(), null, new yl4((Object) hj5Var, (byte) 8), false, 1, hj5Var.getResourceProvider());
        j80Var.u(hj5Var.V);
        jo joVar = yubVar.c;
        float d = joVar.d();
        float height = yubVar.getHeight();
        float M = bm.M(12.0f);
        float max = Math.max(height, (M * 2.0f) + d);
        float height2 = joVar.getHeight() / 2.0f;
        if (ii6.a0) {
            float f3 = -M;
            float f4 = height / 2.0f;
            rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
        } else {
            float f5 = height / 2.0f;
            rectF = new RectF((joVar.getWidth() + M) - max, height2 - f5, joVar.getWidth() + M, height2 + f5);
        }
        hj5Var.showSimpleMenu(joVar, rectF, -bm.M(8.0f), bm.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) j80Var.b, true, null);
    }

    @Override // tf9
    public final boolean z(View view) {
        return false;
    }

    @Override // tf9
    public final void l(View view, float f, float f2) {
    }
}
