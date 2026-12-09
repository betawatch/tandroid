// default package

import android.location.Location;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi5 implements we9, mi6 {
    public final /* synthetic */ ki5 a;

    public /* synthetic */ gi5(ki5 ki5Var) {
        this.a = ki5Var;
    }

    @Override // mi6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ki5 ki5Var = this.a;
        Location location = ki5Var.V;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        ki5Var.U = messageMedia.address;
    }

    @Override // we9
    public final void c(float f, float f2, int i, View view) {
        boolean z = view instanceof evb;
        ki5 ki5Var = this.a;
        if (z) {
            if (!bm.K1(ki5Var)) {
                return;
            }
            qi6 qi6Var = new qi6(4);
            qi6Var.m0 = 0L;
            qi6Var.M0 = new gi5(ki5Var);
            ki5Var.presentFragment(qi6Var);
        }
        if (!(view instanceof gtb) || ki5Var.Q == 5) {
            return;
        }
        o8 o8Var = ki5Var.x;
        if (o8Var == null || !o8Var.isShowing()) {
            i80 i80Var = new i80(ki5Var.getParentActivity(), null, new so4((Object) ki5Var, (byte) 7), true, 1, null);
            i80Var.u(ki5Var.X);
            o8 o8Var2 = new o8((ActionBarPopupWindow$ActionBarPopupWindowLayout) i80Var.b, -2, -2);
            ki5Var.x = o8Var2;
            o8Var2.e = true;
            o8Var2.c = (short) 220;
            o8Var2.setOutsideTouchable(true);
            ki5Var.x.setClippingEnabled(true);
            ki5Var.x.setAnimationStyle(R.style.PopupContextAnimation);
            ki5Var.x.setFocusable(true);
            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) i80Var.b).measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
            ki5Var.x.setInputMethodMode(2);
            ki5Var.x.getContentView().setFocusableInTouchMode(true);
            ki5Var.x.showAtLocation(ki5Var.getFragmentView(), 0, (int) (view.getX() + f), (int) ((((ActionBarPopupWindow$ActionBarPopupWindowLayout) i80Var.b).getMeasuredHeight() / 2.0f) + view.getY() + f2));
            ki5Var.x.b();
        }
    }

    @Override // we9
    public final boolean p0(View view) {
        return false;
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
    }
}
