// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class hla extends gla {
    public Activity a0;
    public final Rect b0;
    public int c0;
    public boolean d0;

    public hla(Context context, Activity activity) {
        super(context, null);
        this.b0 = new Rect();
        setActivity(activity);
    }

    @Override // gla
    public int J() {
        View rootView = getRootView();
        Rect rect = this.b0;
        getWindowVisibleDisplayFrame(rect);
        if (this.d0) {
            return ((rootView.getHeight() - (rect.top != 0 ? pm.m : 0)) - pm.s1(rootView)) - (rect.bottom - rect.top);
        }
        int height = (this.a0.getWindow().getDecorView().getHeight() - pm.s1(rootView)) - rootView.getBottom();
        if (height <= Math.max(pm.M(10.0f), pm.m)) {
            return 0;
        }
        return height;
    }

    @Override // gla
    public void K() {
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.c0 = J();
        Point point = pm.q;
        post(new hu7((Object) this, point.x > point.y, (byte) 14));
    }

    @Override // gla
    public int getKeyboardHeight() {
        return this.c0;
    }

    @Override // gla, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
