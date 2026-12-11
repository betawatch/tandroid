// default package

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi5 implements ne9, li6 {
    public final /* synthetic */ ji5 a;

    public /* synthetic */ fi5(ji5 ji5Var) {
        this.a = ji5Var;
    }

    @Override // li6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ji5 ji5Var = this.a;
        Location location = ji5Var.T;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        ji5Var.S = messageMedia.address;
    }

    @Override // ne9
    public final void c(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof avb;
        ji5 ji5Var = this.a;
        if (z) {
            if (!am.K1(ji5Var)) {
                return;
            }
            pi6 pi6Var = new pi6(4);
            pi6Var.m0 = 0L;
            pi6Var.M0 = new fi5(ji5Var);
            ji5Var.presentFragment(pi6Var);
        }
        if (!(view instanceof btb) || ji5Var.O == 5) {
            return;
        }
        btb btbVar = (btb) view;
        i80 i80Var = new i80(ji5Var.getParentActivity(), null, new fj4((Object) ji5Var, (byte) 9), false, 1, ji5Var.getResourceProvider());
        i80Var.u(ji5Var.V);
        io ioVar = btbVar.c;
        float d = ioVar.d();
        float height = btbVar.getHeight();
        float M = am.M(12.0f);
        float max = Math.max(height, (M * 2.0f) + d);
        float height2 = ioVar.getHeight() / 2.0f;
        if (jh6.a0) {
            float f3 = -M;
            float f4 = height / 2.0f;
            rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
        } else {
            float f5 = height / 2.0f;
            rectF = new RectF((ioVar.getWidth() + M) - max, height2 - f5, ioVar.getWidth() + M, height2 + f5);
        }
        ji5Var.showSimpleMenu(ioVar, rectF, -am.M(8.0f), am.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) i80Var.b, true, null);
    }

    @Override // ne9
    public final boolean o0(View view) {
        return false;
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
    }
}
