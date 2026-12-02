// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class lq7 extends aj4 {
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // aj4, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft() + (ol.M(11.5f) << 1);
        int i3 = 0;
        int i4 = 0;
        while (i3 < getTabsCount()) {
            i4 = dn9.w(24.0f, ((i3 < 0 || i3 >= getTabsCount()) ? null : (wi4) this.h.get(i3)).a(false), i4);
            i3++;
        }
        int round = getTabsCount() > 0 ? Math.round((i4 * 0.25f) / getTabsCount()) : 0;
        setExtraTabWidth(round);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((getTabsCount() * round) + i4 + paddingRight, TLObject.FLAG_30), i2);
    }
}
