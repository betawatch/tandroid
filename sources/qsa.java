// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class qsa extends psa {
    public Activity q0;
    public final Rect r0;
    public int s0;
    public boolean t0;

    public qsa(Context context, Activity activity) {
        super(context, null);
        this.r0 = new Rect();
        setActivity(activity);
    }

    @Override // psa
    public int R() {
        View rootView = getRootView();
        Rect rect = this.r0;
        getWindowVisibleDisplayFrame(rect);
        if (this.t0) {
            return ((rootView.getHeight() - (rect.top != 0 ? ol.m : 0)) - ol.p1(rootView)) - (rect.bottom - rect.top);
        }
        int height = (this.q0.getWindow().getDecorView().getHeight() - ol.p1(rootView)) - rootView.getBottom();
        if (height <= Math.max(ol.M(10.0f), ol.m)) {
            return 0;
        }
        return height;
    }

    @Override // psa
    public void S() {
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.s0 = R();
        Point point = ol.q;
        post(new r88((byte) 16, (Object) this, point.x > point.y));
    }

    @Override // psa
    public int getKeyboardHeight() {
        return this.s0;
    }

    @Override // psa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
