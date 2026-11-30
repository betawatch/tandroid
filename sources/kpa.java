// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class kpa extends jpa {
    public Activity g0;
    public final Rect h0;
    public int i0;
    public boolean j0;

    public kpa(Context context, Activity activity) {
        super(context, null);
        this.h0 = new Rect();
        setActivity(activity);
    }

    @Override // jpa
    public int Q() {
        View rootView = getRootView();
        Rect rect = this.h0;
        getWindowVisibleDisplayFrame(rect);
        if (this.j0) {
            return ((rootView.getHeight() - (rect.top != 0 ? gl.m : 0)) - gl.p1(rootView)) - (rect.bottom - rect.top);
        }
        int height = (this.g0.getWindow().getDecorView().getHeight() - gl.p1(rootView)) - rootView.getBottom();
        if (height <= Math.max(gl.M(10.0f), gl.m)) {
            return 0;
        }
        return height;
    }

    @Override // jpa
    public void R() {
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.i0 = Q();
        Point point = gl.q;
        post(new q58((byte) 16, (Object) this, point.x > point.y));
    }

    @Override // jpa
    public int getKeyboardHeight() {
        return this.i0;
    }

    @Override // jpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        R();
    }

    public void setActivity(Activity activity) {
        this.g0 = activity;
    }

    public void setWithoutWindow(boolean z) {
        this.j0 = z;
    }
}
