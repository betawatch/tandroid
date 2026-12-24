// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class j6b extends i6b {
    public Activity a0;
    public final Rect b0;
    public int c0;
    public boolean d0;

    public j6b(Context context, Activity activity) {
        super(context, null);
        this.b0 = new Rect();
        setActivity(activity);
    }

    @Override // i6b
    public int J() {
        View rootView = getRootView();
        Rect rect = this.b0;
        getWindowVisibleDisplayFrame(rect);
        if (this.d0) {
            return ((rootView.getHeight() - (rect.top != 0 ? cn.m : 0)) - cn.s1(rootView)) - (rect.bottom - rect.top);
        }
        int height = (this.a0.getWindow().getDecorView().getHeight() - cn.s1(rootView)) - rootView.getBottom();
        if (height <= Math.max(cn.M(10.0f), cn.m)) {
            return 0;
        }
        return height;
    }

    @Override // i6b
    public void K() {
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.c0 = J();
        Point point = cn.q;
        post(new ad8((byte) 13, (Object) this, point.x > point.y));
    }

    @Override // i6b
    public int getKeyboardHeight() {
        return this.c0;
    }

    @Override // i6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
