// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class n38 extends psa {
    public final /* synthetic */ byte q0;
    public final /* synthetic */ FrameLayout r0;
    public final /* synthetic */ e s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n38(e eVar, Context context, FrameLayout frameLayout, byte b) {
        super(context, null);
        this.q0 = b;
        this.s0 = eVar;
        this.r0 = frameLayout;
    }

    @Override // psa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        bra braVar;
        int measuredHeight2;
        byte b = this.q0;
        e eVar = this.s0;
        FrameLayout frameLayout = this.r0;
        switch (b) {
            case 0:
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (passcodeActivity.w.getVisibility() == 8 || R() < pl.M(20.0f)) {
                    if (passcodeActivity.w.getVisibility() != 8) {
                        int measuredWidth = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight() - pl.M(230.0f);
                        frameLayout.layout(0, 0, measuredWidth, measuredHeight);
                    } else {
                        int measuredWidth2 = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight();
                        frameLayout.layout(0, 0, measuredWidth2, measuredHeight);
                    }
                } else if (passcodeActivity.o0()) {
                    int measuredWidth3 = getMeasuredWidth();
                    measuredHeight = R() + (getMeasuredHeight() - pl.M(230.0f));
                    frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
                } else {
                    int measuredWidth4 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight();
                    frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
                }
                braVar = ((e) passcodeActivity).simpleActionBar;
                View view = braVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                passcodeActivity.w.layout(0, measuredHeight, getMeasuredWidth(), pl.M(230.0f) + measuredHeight);
                S();
                break;
            default:
                beb bebVar = (beb) frameLayout;
                pdc pdcVar = (pdc) eVar;
                if (pdcVar.f0.getVisibility() == 8 || R() < pl.M(20.0f)) {
                    if (pdcVar.f0.getVisibility() != 8) {
                        int measuredWidth5 = getMeasuredWidth();
                        measuredHeight2 = getMeasuredHeight() - pl.M(230.0f);
                        bebVar.layout(0, 0, measuredWidth5, measuredHeight2);
                    } else {
                        int measuredWidth6 = getMeasuredWidth();
                        measuredHeight2 = getMeasuredHeight();
                        bebVar.layout(0, 0, measuredWidth6, measuredHeight2);
                    }
                } else if (pdcVar.m0()) {
                    int measuredWidth7 = getMeasuredWidth();
                    measuredHeight2 = R() + (getMeasuredHeight() - pl.M(230.0f));
                    bebVar.layout(0, 0, measuredWidth7, measuredHeight2);
                } else {
                    int measuredWidth8 = getMeasuredWidth();
                    measuredHeight2 = getMeasuredHeight();
                    bebVar.layout(0, 0, measuredWidth8, measuredHeight2);
                }
                pdcVar.f0.layout(0, measuredHeight2, getMeasuredWidth(), pl.M(230.0f) + measuredHeight2);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        bra braVar;
        byte b = this.q0;
        FrameLayout frameLayout = this.r0;
        e eVar = this.s0;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((passcodeActivity.w.getVisibility() == 8 || R() >= pl.M(20.0f)) ? size2 : size2 - pl.M(230.0f), TLObject.FLAG_30));
                passcodeActivity.w.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(230.0f), TLObject.FLAG_30));
                braVar = ((e) passcodeActivity).simpleActionBar;
                View view = braVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                    break;
                }
                break;
            default:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                pdc pdcVar = (pdc) eVar;
                if (pdcVar.f0.getVisibility() != 8 && R() < pl.M(20.0f)) {
                    size4 -= pl.M(230.0f);
                }
                ((beb) frameLayout).measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30));
                pdcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(230.0f), TLObject.FLAG_30));
                break;
        }
    }
}
