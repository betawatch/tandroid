// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class c6b extends b6b {
    public Activity a0;
    public final Rect b0;
    public int c0;
    public boolean d0;

    public c6b(Context context, Activity activity) {
        super(context, null);
        this.b0 = new Rect();
        setActivity(activity);
    }

    @Override // b6b
    public int J() {
        View rootView = getRootView();
        Rect rect = this.b0;
        getWindowVisibleDisplayFrame(rect);
        if (this.d0) {
            return ((rootView.getHeight() - (rect.top != 0 ? an.m : 0)) - an.s1(rootView)) - (rect.bottom - rect.top);
        }
        int height = (this.a0.getWindow().getDecorView().getHeight() - an.s1(rootView)) - rootView.getBottom();
        if (height <= Math.max(an.M(10.0f), an.m)) {
            return 0;
        }
        return height;
    }

    @Override // b6b
    public void K() {
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.c0 = J();
        Point point = an.q;
        post(new vc8((byte) 13, (Object) this, point.x > point.y));
    }

    @Override // b6b
    public int getKeyboardHeight() {
        return this.c0;
    }

    @Override // b6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        K();
    }

    public void setActivity(Activity activity) {
        this.a0 = activity;
    }

    public void setWithoutWindow(boolean z) {
        this.d0 = z;
    }
}
