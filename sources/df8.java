// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class df8 extends b6b {
    public final /* synthetic */ FrameLayout a0;
    public final /* synthetic */ PasscodeActivity b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df8(PasscodeActivity passcodeActivity, Context context, FrameLayout frameLayout) {
        super(context, null);
        this.b0 = passcodeActivity;
        this.a0 = frameLayout;
    }

    @Override // b6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        n4b n4bVar;
        PasscodeActivity passcodeActivity = this.b0;
        int visibility = passcodeActivity.w.getVisibility();
        FrameLayout frameLayout = this.a0;
        if (visibility == 8 || J() < an.M(20.0f)) {
            if (passcodeActivity.w.getVisibility() != 8) {
                int measuredWidth = getMeasuredWidth();
                measuredHeight = getMeasuredHeight() - an.M(230.0f);
                frameLayout.layout(0, 0, measuredWidth, measuredHeight);
            } else {
                int measuredWidth2 = getMeasuredWidth();
                measuredHeight = getMeasuredHeight();
                frameLayout.layout(0, 0, measuredWidth2, measuredHeight);
            }
        } else if (passcodeActivity.w0()) {
            int measuredWidth3 = getMeasuredWidth();
            measuredHeight = J() + (getMeasuredHeight() - an.M(230.0f));
            frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
        } else {
            int measuredWidth4 = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
            frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
        }
        n4bVar = ((e) passcodeActivity).simpleActionBar;
        View view = n4bVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
        if (view != null && view.getParent() == this) {
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
        passcodeActivity.w.layout(0, measuredHeight, getMeasuredWidth(), an.M(230.0f) + measuredHeight);
        K();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        n4b n4bVar;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        PasscodeActivity passcodeActivity = this.b0;
        this.a0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((passcodeActivity.w.getVisibility() == 8 || J() >= an.M(20.0f)) ? size2 : size2 - an.M(230.0f), TLObject.FLAG_30));
        passcodeActivity.w.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(230.0f), TLObject.FLAG_30));
        n4bVar = ((e) passcodeActivity).simpleActionBar;
        View view = n4bVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
        if (view == null || view.getParent() != this) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
    }
}
