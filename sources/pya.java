// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class pya extends oya {
    public Activity U;
    public final Rect V;
    public int W;
    public boolean a0;

    public pya(Context context, Activity activity) {
        super(context, null);
        this.V = new Rect();
        setActivity(activity);
    }

    @Override // oya
    public int J() {
        View rootView = getRootView();
        Rect rect = this.V;
        getWindowVisibleDisplayFrame(rect);
        if (this.a0) {
            return ((rootView.getHeight() - (rect.top != 0 ? bm.m : 0)) - bm.s1(rootView)) - (rect.bottom - rect.top);
        }
        int height = (this.U.getWindow().getDecorView().getHeight() - bm.s1(rootView)) - rootView.getBottom();
        if (height <= Math.max(bm.M(10.0f), bm.m)) {
            return 0;
        }
        return height;
    }

    @Override // oya
    public void K() {
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.W = J();
        Point point = bm.q;
        post(new n68((byte) 14, (Object) this, point.x > point.y));
    }

    @Override // oya
    public int getKeyboardHeight() {
        return this.W;
    }

    @Override // oya, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        K();
    }

    public void setActivity(Activity activity) {
        this.U = activity;
    }

    public void setWithoutWindow(boolean z) {
        this.a0 = z;
    }
}
