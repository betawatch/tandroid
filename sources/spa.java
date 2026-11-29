// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class spa extends rpa {
    public Activity m0;
    public final Rect n0;
    public int o0;
    public boolean p0;

    public spa(Context context, Activity activity) {
        super(context, null);
        this.n0 = new Rect();
        setActivity(activity);
    }

    @Override // rpa
    public int Q() {
        View rootView = getRootView();
        Rect rect = this.n0;
        getWindowVisibleDisplayFrame(rect);
        if (this.p0) {
            return ((rootView.getHeight() - (rect.top != 0 ? hm.m : 0)) - hm.o1(rootView)) - (rect.bottom - rect.top);
        }
        int height = (this.m0.getWindow().getDecorView().getHeight() - hm.o1(rootView)) - rootView.getBottom();
        if (height <= Math.max(hm.L(10.0f), hm.m)) {
            return 0;
        }
        return height;
    }

    @Override // rpa
    public void R() {
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.o0 = Q();
        Point point = hm.q;
        post(new z58((byte) 16, (Object) this, point.x > point.y));
    }

    @Override // rpa
    public int getKeyboardHeight() {
        return this.o0;
    }

    @Override // rpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        R();
    }

    public void setActivity(Activity activity) {
        this.m0 = activity;
    }

    public void setWithoutWindow(boolean z) {
        this.p0 = z;
    }
}
