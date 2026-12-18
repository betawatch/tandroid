// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class m4b extends l4b {
    public Activity a0;
    public final Rect b0;
    public int c0;
    public boolean d0;

    public m4b(Context context, Activity activity) {
        super(context, null);
        this.b0 = new Rect();
        setActivity(activity);
    }

    @Override // l4b
    public int J() {
        View rootView = getRootView();
        Rect rect = this.b0;
        getWindowVisibleDisplayFrame(rect);
        if (this.d0) {
            return ((rootView.getHeight() - (rect.top != 0 ? cm.m : 0)) - cm.r1(rootView)) - (rect.bottom - rect.top);
        }
        int height = (this.a0.getWindow().getDecorView().getHeight() - cm.r1(rootView)) - rootView.getBottom();
        if (height <= Math.max(cm.M(10.0f), cm.m)) {
            return 0;
        }
        return height;
    }

    @Override // l4b
    public void K() {
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.c0 = J();
        Point point = cm.q;
        post(new lb8((byte) 13, (Object) this, point.x > point.y));
    }

    @Override // l4b
    public int getKeyboardHeight() {
        return this.c0;
    }

    @Override // l4b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
