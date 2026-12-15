// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class c78 extends mwa {
    public final /* synthetic */ FrameLayout U;
    public final /* synthetic */ PasscodeActivity V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c78(PasscodeActivity passcodeActivity, Context context, FrameLayout frameLayout) {
        super(context, null);
        this.V = passcodeActivity;
        this.U = frameLayout;
    }

    @Override // mwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        bva bvaVar;
        PasscodeActivity passcodeActivity = this.V;
        int visibility = passcodeActivity.w.getVisibility();
        FrameLayout frameLayout = this.U;
        if (visibility == 8 || J() < bm.M(20.0f)) {
            if (passcodeActivity.w.getVisibility() != 8) {
                int measuredWidth = getMeasuredWidth();
                measuredHeight = getMeasuredHeight() - bm.M(230.0f);
                frameLayout.layout(0, 0, measuredWidth, measuredHeight);
            } else {
                int measuredWidth2 = getMeasuredWidth();
                measuredHeight = getMeasuredHeight();
                frameLayout.layout(0, 0, measuredWidth2, measuredHeight);
            }
        } else if (passcodeActivity.p0()) {
            int measuredWidth3 = getMeasuredWidth();
            measuredHeight = J() + (getMeasuredHeight() - bm.M(230.0f));
            frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
        } else {
            int measuredWidth4 = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
            frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
        }
        bvaVar = ((e) passcodeActivity).simpleActionBar;
        View view = bvaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
        if (view != null && view.getParent() == this) {
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
        passcodeActivity.w.layout(0, measuredHeight, getMeasuredWidth(), bm.M(230.0f) + measuredHeight);
        K();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        bva bvaVar;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        PasscodeActivity passcodeActivity = this.V;
        this.U.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((passcodeActivity.w.getVisibility() == 8 || J() >= bm.M(20.0f)) ? size2 : size2 - bm.M(230.0f), TLObject.FLAG_30));
        passcodeActivity.w.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(230.0f), TLObject.FLAG_30));
        bvaVar = ((e) passcodeActivity).simpleActionBar;
        View view = bvaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
        if (view == null || view.getParent() != this) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
    }
}
