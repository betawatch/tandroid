// default package

import android.graphics.RectF;
import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp5 implements jo9, aq6 {
    public final /* synthetic */ jp5 a;

    public /* synthetic */ fp5(jp5 jp5Var) {
        this.a = jp5Var;
    }

    @Override // jo9
    public final boolean G(View view) {
        return false;
    }

    @Override // aq6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        jp5 jp5Var = this.a;
        Location location = jp5Var.W;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        jp5Var.V = messageMedia.address;
    }

    @Override // jo9
    public final void f(float f, float f2, int i, View view) {
        RectF rectF;
        boolean z = view instanceof b7c;
        jp5 jp5Var = this.a;
        if (z) {
            if (!cn.L1(jp5Var)) {
                return;
            }
            eq6 eq6Var = new eq6(4);
            eq6Var.p0 = 0L;
            eq6Var.P0 = new fp5(jp5Var);
            jp5Var.presentFragment(eq6Var);
        }
        if (!(view instanceof c5c) || jp5Var.R == 5) {
            return;
        }
        c5c c5cVar = (c5c) view;
        u90 u90Var = new u90(jp5Var.getParentActivity(), null, new oo4((Object) jp5Var, (byte) 8), false, 1, jp5Var.getResourceProvider());
        u90Var.u(jp5Var.Y);
        kp kpVar = c5cVar.c;
        float d = kpVar.d();
        float height = c5cVar.getHeight();
        float M = cn.M(12.0f);
        float max = Math.max(height, (M * 2.0f) + d);
        float height2 = kpVar.getHeight() / 2.0f;
        if (xo6.a0) {
            float f3 = -M;
            float f4 = height / 2.0f;
            rectF = new RectF(f3, height2 - f4, max + f3, height2 + f4);
        } else {
            float f5 = height / 2.0f;
            rectF = new RectF((kpVar.getWidth() + M) - max, height2 - f5, kpVar.getWidth() + M, height2 + f5);
        }
        jp5Var.showSimpleMenu(kpVar, rectF, -cn.M(8.0f), cn.M(8.0f), (ActionBarPopupWindow$ActionBarPopupWindowLayout) u90Var.b, true, null);
    }

    @Override // jo9
    public final void x(View view, float f, float f2) {
    }
}
