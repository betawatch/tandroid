// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class j68 extends hva {
    public final /* synthetic */ byte T;
    public final /* synthetic */ FrameLayout U;
    public final /* synthetic */ e V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j68(e eVar, Context context, FrameLayout frameLayout, byte b) {
        super(context, null);
        this.T = b;
        this.V = eVar;
        this.U = frameLayout;
    }

    @Override // hva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        xta xtaVar;
        int measuredHeight2;
        byte b = this.T;
        e eVar = this.V;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (passcodeActivity.w.getVisibility() == 8 || J() < bm.M(20.0f)) {
                    if (passcodeActivity.w.getVisibility() != 8) {
                        int measuredWidth = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight() - bm.M(230.0f);
                        frameLayout.layout(0, 0, measuredWidth, measuredHeight);
                    } else {
                        int measuredWidth2 = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight();
                        frameLayout.layout(0, 0, measuredWidth2, measuredHeight);
                    }
                } else if (passcodeActivity.o0()) {
                    int measuredWidth3 = getMeasuredWidth();
                    measuredHeight = J() + (getMeasuredHeight() - bm.M(230.0f));
                    frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
                } else {
                    int measuredWidth4 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight();
                    frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
                }
                xtaVar = ((e) passcodeActivity).simpleActionBar;
                View view = xtaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                passcodeActivity.w.layout(0, measuredHeight, getMeasuredWidth(), bm.M(230.0f) + measuredHeight);
                K();
                break;
            default:
                rcb rcbVar = (rcb) frameLayout;
                fgc fgcVar = (fgc) eVar;
                if (fgcVar.f0.getVisibility() == 8 || J() < bm.M(20.0f)) {
                    if (fgcVar.f0.getVisibility() != 8) {
                        int measuredWidth5 = getMeasuredWidth();
                        measuredHeight2 = getMeasuredHeight() - bm.M(230.0f);
                        rcbVar.layout(0, 0, measuredWidth5, measuredHeight2);
                    } else {
                        int measuredWidth6 = getMeasuredWidth();
                        measuredHeight2 = getMeasuredHeight();
                        rcbVar.layout(0, 0, measuredWidth6, measuredHeight2);
                    }
                } else if (fgcVar.m0()) {
                    int measuredWidth7 = getMeasuredWidth();
                    measuredHeight2 = J() + (getMeasuredHeight() - bm.M(230.0f));
                    rcbVar.layout(0, 0, measuredWidth7, measuredHeight2);
                } else {
                    int measuredWidth8 = getMeasuredWidth();
                    measuredHeight2 = getMeasuredHeight();
                    rcbVar.layout(0, 0, measuredWidth8, measuredHeight2);
                }
                fgcVar.f0.layout(0, measuredHeight2, getMeasuredWidth(), bm.M(230.0f) + measuredHeight2);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        xta xtaVar;
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        e eVar = this.V;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((passcodeActivity.w.getVisibility() == 8 || J() >= bm.M(20.0f)) ? size2 : size2 - bm.M(230.0f), TLObject.FLAG_30));
                passcodeActivity.w.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(230.0f), TLObject.FLAG_30));
                xtaVar = ((e) passcodeActivity).simpleActionBar;
                View view = xtaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                    break;
                }
                break;
            default:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                fgc fgcVar = (fgc) eVar;
                if (fgcVar.f0.getVisibility() != 8 && J() < bm.M(20.0f)) {
                    size4 -= bm.M(230.0f);
                }
                ((rcb) frameLayout).measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30));
                fgcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(230.0f), TLObject.FLAG_30));
                break;
        }
    }
}
