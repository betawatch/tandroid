// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class cva extends bva {
    public Activity T;
    public final Rect U;
    public int V;
    public boolean W;

    public cva(Context context, Activity activity) {
        super(context, null);
        this.U = new Rect();
        setActivity(activity);
    }

    @Override // bva
    public int J() {
        View rootView = getRootView();
        Rect rect = this.U;
        getWindowVisibleDisplayFrame(rect);
        if (this.W) {
            return ((rootView.getHeight() - (rect.top != 0 ? am.m : 0)) - am.r1(rootView)) - (rect.bottom - rect.top);
        }
        int height = (this.T.getWindow().getDecorView().getHeight() - am.r1(rootView)) - rootView.getBottom();
        if (height <= Math.max(am.M(10.0f), am.m)) {
            return 0;
        }
        return height;
    }

    @Override // bva
    public void K() {
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.V = J();
        Point point = am.q;
        post(new cb8((byte) 13, (Object) this, point.x > point.y));
    }

    @Override // bva
    public int getKeyboardHeight() {
        return this.V;
    }

    @Override // bva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        K();
    }

    public void setActivity(Activity activity) {
        this.T = activity;
    }

    public void setWithoutWindow(boolean z) {
        this.W = z;
    }
}
