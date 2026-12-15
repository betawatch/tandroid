// default package

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj5 implements vf9, mj6 {
    public final /* synthetic */ jj5 a;

    public /* synthetic */ fj5(jj5 jj5Var) {
        this.a = jj5Var;
    }

    @Override // mj6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        jj5 jj5Var = this.a;
        Location location = jj5Var.T;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        jj5Var.S = messageMedia.address;
    }

    @Override // vf9
    public final void g(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof ywb;
        jj5 jj5Var = this.a;
        if (z) {
            if (!bm.K1(jj5Var)) {
                return;
            }
            qj6 qj6Var = new qj6(4);
            qj6Var.m0 = 0L;
            qj6Var.M0 = new fj5(jj5Var);
            jj5Var.presentFragment(qj6Var);
        }
        if (!(view instanceof avb) || jj5Var.O == 5) {
            return;
        }
        avb avbVar = (avb) view;
        j80 j80Var = new j80(jj5Var.getParentActivity(), null, new yl4((Object) jj5Var, (byte) 8), false, 1, jj5Var.getResourceProvider());
        j80Var.u(jj5Var.V);
        jo joVar = avbVar.c;
        float d = joVar.d();
        float height = avbVar.getHeight();
        float M = bm.M(12.0f);
        float max = Math.max(height, (M * 2.0f) + d);
        float height2 = joVar.getHeight() / 2.0f;
        if (ki6.a0) {
            float f3 = -M;
            float f4 = height / 2.0f;
            rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
        } else {
            float f5 = height / 2.0f;
            rectF = new RectF((joVar.getWidth() + M) - max, height2 - f5, joVar.getWidth() + M, height2 + f5);
        }
        jj5Var.showSimpleMenu(joVar, rectF, -bm.M(8.0f), bm.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) j80Var.b, true, null);
    }

    @Override // vf9
    public final boolean z(View view) {
        return false;
    }

    @Override // vf9
    public final void l(View view, float f, float f2) {
    }
}
