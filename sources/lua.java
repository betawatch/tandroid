// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class lua extends kua {
    public Activity T;
    public final Rect U;
    public int V;
    public boolean W;

    public lua(Context context, Activity activity) {
        super(context, null);
        this.U = new Rect();
        setActivity(activity);
    }

    @Override // kua
    public int J() {
        View rootView = getRootView();
        Rect rect = this.U;
        getWindowVisibleDisplayFrame(rect);
        if (this.W) {
            return ((rootView.getHeight() - (rect.top != 0 ? ul.m : 0)) - ul.q1(rootView)) - (rect.bottom - rect.top);
        }
        int height = (this.T.getWindow().getDecorView().getHeight() - ul.q1(rootView)) - rootView.getBottom();
        if (height <= Math.max(ul.M(10.0f), ul.m)) {
            return 0;
        }
        return height;
    }

    @Override // kua
    public void K() {
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.V = J();
        Point point = ul.q;
        post(new ga8((byte) 13, (Object) this, point.x > point.y));
    }

    @Override // kua
    public int getKeyboardHeight() {
        return this.V;
    }

    @Override // kua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
