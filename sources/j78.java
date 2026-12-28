// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class j78 extends zua {
    public final /* synthetic */ byte a0 = 1;
    public final Object b0;
    public final /* synthetic */ uv7 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j78(Context context, zt0 zt0Var) {
        super(context, null);
        this.c0 = zt0Var;
        this.b0 = new bl2((byte) 17);
    }

    @Override // zua
    public final boolean H() {
        switch (this.a0) {
            case 1:
                return false;
            default:
                return super.H();
        }
    }

    @Override // zua
    public final boolean I() {
        switch (this.a0) {
            case 1:
                return false;
            default:
                return super.I();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a0) {
            case 1:
                if (view != ((zt0) this.c0)) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yv7.d4, 31);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.save();
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, nm.M(45.0f), getHeight());
                ((bl2) this.b0).l(canvas, rectF, 0, 1.0f);
                canvas.restore();
                canvas.restore();
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // zua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        mta mtaVar;
        switch (this.a0) {
            case 0:
                FrameLayout frameLayout = (FrameLayout) this.b0;
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.c0;
                if (passcodeActivity.w.getVisibility() == 8 || J() < nm.M(20.0f)) {
                    if (passcodeActivity.w.getVisibility() != 8) {
                        int measuredWidth = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight() - nm.M(230.0f);
                        frameLayout.layout(0, 0, measuredWidth, measuredHeight);
                    } else {
                        int measuredWidth2 = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight();
                        frameLayout.layout(0, 0, measuredWidth2, measuredHeight);
                    }
                } else if (passcodeActivity.w0()) {
                    int measuredWidth3 = getMeasuredWidth();
                    measuredHeight = J() + (getMeasuredHeight() - nm.M(230.0f));
                    frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
                } else {
                    int measuredWidth4 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight();
                    frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
                }
                mtaVar = ((e) passcodeActivity).simpleActionBar;
                View view = mtaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                passcodeActivity.w.layout(0, measuredHeight, getMeasuredWidth(), nm.M(230.0f) + measuredHeight);
                K();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        mta mtaVar;
        byte b = this.a0;
        uv7 uv7Var = this.c0;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                PasscodeActivity passcodeActivity = (PasscodeActivity) uv7Var;
                ((FrameLayout) this.b0).measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((passcodeActivity.w.getVisibility() == 8 || J() >= nm.M(20.0f)) ? size2 : size2 - nm.M(230.0f), TLObject.FLAG_30));
                passcodeActivity.w.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(230.0f), TLObject.FLAG_30));
                mtaVar = ((e) passcodeActivity).simpleActionBar;
                View view = mtaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                zt0 zt0Var = (zt0) uv7Var;
                zt0Var.measure(View.MeasureSpec.makeMeasureSpec(nm.q.x, TLObject.FLAG_30), i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), zt0Var.getMeasuredHeight() + nm.M(24.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j78(PasscodeActivity passcodeActivity, Context context, FrameLayout frameLayout) {
        super(context, null);
        this.c0 = passcodeActivity;
        this.b0 = frameLayout;
    }
}
