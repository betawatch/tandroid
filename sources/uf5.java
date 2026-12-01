// default package

import android.location.Location;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf5 implements ib9, xf6 {
    public final /* synthetic */ yf5 a;

    public /* synthetic */ uf5(yf5 yf5Var) {
        this.a = yf5Var;
    }

    @Override // xf6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        yf5 yf5Var = this.a;
        Location location = yf5Var.V;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        yf5Var.U = messageMedia.address;
    }

    @Override // ib9
    public final boolean f0(View view) {
        return false;
    }

    @Override // ib9
    public final void h(float f, float f2, int i, View view) {
        boolean z = view instanceof trb;
        yf5 yf5Var = this.a;
        if (z) {
            if (!gl.I1(yf5Var)) {
                return;
            }
            bg6 bg6Var = new bg6(4);
            bg6Var.m0 = 0L;
            bg6Var.M0 = new uf5(yf5Var);
            yf5Var.presentFragment(bg6Var);
        }
        if (!(view instanceof vpb) || yf5Var.Q == 5) {
            return;
        }
        m8 m8Var = yf5Var.x;
        if (m8Var == null || !m8Var.isShowing()) {
            k70 k70Var = new k70(yf5Var.getParentActivity(), null, new mi4((Object) yf5Var, (byte) 7), true, 1, null);
            k70Var.u(yf5Var.X);
            m8 m8Var2 = new m8((ActionBarPopupWindow$ActionBarPopupWindowLayout) k70Var.b, -2, -2);
            yf5Var.x = m8Var2;
            m8Var2.e = true;
            m8Var2.c = (short) 220;
            m8Var2.setOutsideTouchable(true);
            yf5Var.x.setClippingEnabled(true);
            yf5Var.x.setAnimationStyle(R.style.PopupContextAnimation);
            yf5Var.x.setFocusable(true);
            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) k70Var.b).measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
            yf5Var.x.setInputMethodMode(2);
            yf5Var.x.getContentView().setFocusableInTouchMode(true);
            yf5Var.x.showAtLocation(yf5Var.getFragmentView(), 0, (int) (view.getX() + f), (int) ((((ActionBarPopupWindow$ActionBarPopupWindowLayout) k70Var.b).getMeasuredHeight() / 2.0f) + view.getY() + f2));
            yf5Var.x.b();
        }
    }

    @Override // ib9
    public final void H(View view, float f, float f2) {
    }
}
