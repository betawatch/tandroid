// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c58 extends kua {
    public final /* synthetic */ byte T;
    public final /* synthetic */ FrameLayout U;
    public final /* synthetic */ e V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c58(e eVar, Context context, FrameLayout frameLayout, byte b) {
        super(context, null);
        this.T = b;
        this.V = eVar;
        this.U = frameLayout;
    }

    @Override // kua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        ata ataVar;
        int measuredHeight2;
        byte b = this.T;
        e eVar = this.V;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (passcodeActivity.w.getVisibility() == 8 || J() < ul.M(20.0f)) {
                    if (passcodeActivity.w.getVisibility() != 8) {
                        int measuredWidth = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight() - ul.M(230.0f);
                        frameLayout.layout(0, 0, measuredWidth, measuredHeight);
                    } else {
                        int measuredWidth2 = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight();
                        frameLayout.layout(0, 0, measuredWidth2, measuredHeight);
                    }
                } else if (passcodeActivity.o0()) {
                    int measuredWidth3 = getMeasuredWidth();
                    measuredHeight = J() + (getMeasuredHeight() - ul.M(230.0f));
                    frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
                } else {
                    int measuredWidth4 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight();
                    frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
                }
                ataVar = ((e) passcodeActivity).simpleActionBar;
                View view = ataVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                passcodeActivity.w.layout(0, measuredHeight, getMeasuredWidth(), ul.M(230.0f) + measuredHeight);
                K();
                break;
            default:
                zfb zfbVar = (zfb) frameLayout;
                lfc lfcVar = (lfc) eVar;
                if (lfcVar.f0.getVisibility() == 8 || J() < ul.M(20.0f)) {
                    if (lfcVar.f0.getVisibility() != 8) {
                        int measuredWidth5 = getMeasuredWidth();
                        measuredHeight2 = getMeasuredHeight() - ul.M(230.0f);
                        zfbVar.layout(0, 0, measuredWidth5, measuredHeight2);
                    } else {
                        int measuredWidth6 = getMeasuredWidth();
                        measuredHeight2 = getMeasuredHeight();
                        zfbVar.layout(0, 0, measuredWidth6, measuredHeight2);
                    }
                } else if (lfcVar.m0()) {
                    int measuredWidth7 = getMeasuredWidth();
                    measuredHeight2 = J() + (getMeasuredHeight() - ul.M(230.0f));
                    zfbVar.layout(0, 0, measuredWidth7, measuredHeight2);
                } else {
                    int measuredWidth8 = getMeasuredWidth();
                    measuredHeight2 = getMeasuredHeight();
                    zfbVar.layout(0, 0, measuredWidth8, measuredHeight2);
                }
                lfcVar.f0.layout(0, measuredHeight2, getMeasuredWidth(), ul.M(230.0f) + measuredHeight2);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ata ataVar;
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        e eVar = this.V;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((passcodeActivity.w.getVisibility() == 8 || J() >= ul.M(20.0f)) ? size2 : size2 - ul.M(230.0f), TLObject.FLAG_30));
                passcodeActivity.w.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(230.0f), TLObject.FLAG_30));
                ataVar = ((e) passcodeActivity).simpleActionBar;
                View view = ataVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                    break;
                }
                break;
            default:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                lfc lfcVar = (lfc) eVar;
                if (lfcVar.f0.getVisibility() != 8 && J() < ul.M(20.0f)) {
                    size4 -= ul.M(230.0f);
                }
                ((zfb) frameLayout).measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30));
                lfcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(230.0f), TLObject.FLAG_30));
                break;
        }
    }
}
