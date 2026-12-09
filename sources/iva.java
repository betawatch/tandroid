// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class iva extends hva {
    public Activity T;
    public final Rect U;
    public int V;
    public boolean W;

    public iva(Context context, Activity activity) {
        super(context, null);
        this.U = new Rect();
        setActivity(activity);
    }

    @Override // hva
    public int J() {
        View rootView = getRootView();
        Rect rect = this.U;
        getWindowVisibleDisplayFrame(rect);
        if (this.W) {
            return ((rootView.getHeight() - (rect.top != 0 ? bm.m : 0)) - bm.r1(rootView)) - (rect.bottom - rect.top);
        }
        int height = (this.T.getWindow().getDecorView().getHeight() - bm.r1(rootView)) - rootView.getBottom();
        if (height <= Math.max(bm.M(10.0f), bm.m)) {
            return 0;
        }
        return height;
    }

    @Override // hva
    public void K() {
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.V = J();
        Point point = bm.q;
        post(new lb8((byte) 13, (Object) this, point.x > point.y));
    }

    @Override // hva
    public int getKeyboardHeight() {
        return this.V;
    }

    @Override // hva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
