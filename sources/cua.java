// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class cua extends bua {
    public Activity q0;
    public final Rect r0;
    public int s0;
    public boolean t0;

    public cua(Context context, Activity activity) {
        super(context, null);
        this.r0 = new Rect();
        setActivity(activity);
    }

    @Override // bua
    public int R() {
        View rootView = getRootView();
        Rect rect = this.r0;
        getWindowVisibleDisplayFrame(rect);
        if (this.t0) {
            return ((rootView.getHeight() - (rect.top != 0 ? pl.m : 0)) - pl.q1(rootView)) - (rect.bottom - rect.top);
        }
        int height = (this.q0.getWindow().getDecorView().getHeight() - pl.q1(rootView)) - rootView.getBottom();
        if (height <= Math.max(pl.M(10.0f), pl.m)) {
            return 0;
        }
        return height;
    }

    @Override // bua
    public void S() {
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.s0 = R();
        Point point = pl.q;
        post(new z98((byte) 13, (Object) this, point.x > point.y));
    }

    @Override // bua
    public int getKeyboardHeight() {
        return this.s0;
    }

    @Override // bua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        S();
    }

    public void setActivity(Activity activity) {
        this.q0 = activity;
    }

    public void setWithoutWindow(boolean z) {
        this.t0 = z;
    }
}
