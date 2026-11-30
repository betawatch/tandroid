// default package

import android.location.Location;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rd5 implements a99, ud6 {
    public final /* synthetic */ vd5 a;

    public /* synthetic */ rd5(vd5 vd5Var) {
        this.a = vd5Var;
    }

    @Override // a99
    public final boolean C(View view) {
        return false;
    }

    @Override // ud6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        vd5 vd5Var = this.a;
        Location location = vd5Var.V;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        vd5Var.U = messageMedia.address;
    }

    @Override // a99
    public final void d(float f, float f2, int i, View view) {
        boolean z = view instanceof gpb;
        vd5 vd5Var = this.a;
        if (z) {
            if (!gl.I1(vd5Var)) {
                return;
            }
            yd6 yd6Var = new yd6(4);
            yd6Var.m0 = 0L;
            yd6Var.M0 = new rd5(vd5Var);
            vd5Var.presentFragment(yd6Var);
        }
        if (!(view instanceof hnb) || vd5Var.Q == 5) {
            return;
        }
        m8 m8Var = vd5Var.x;
        if (m8Var == null || !m8Var.isShowing()) {
            a70 a70Var = new a70(vd5Var.getParentActivity(), null, new ui4((Object) vd5Var, (byte) 6), true, 1, null);
            a70Var.u(vd5Var.X);
            m8 m8Var2 = new m8((ActionBarPopupWindow$ActionBarPopupWindowLayout) a70Var.b, -2, -2);
            vd5Var.x = m8Var2;
            m8Var2.e = true;
            m8Var2.c = (short) 220;
            m8Var2.setOutsideTouchable(true);
            vd5Var.x.setClippingEnabled(true);
            vd5Var.x.setAnimationStyle(R.style.PopupContextAnimation);
            vd5Var.x.setFocusable(true);
            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) a70Var.b).measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
            vd5Var.x.setInputMethodMode(2);
            vd5Var.x.getContentView().setFocusableInTouchMode(true);
            vd5Var.x.showAtLocation(vd5Var.getFragmentView(), 0, (int) (view.getX() + f), (int) ((((ActionBarPopupWindow$ActionBarPopupWindowLayout) a70Var.b).getMeasuredHeight() / 2.0f) + view.getY() + f2));
            vd5Var.x.b();
        }
    }

    @Override // a99
    public final void u(View view, float f, float f2) {
    }
}
