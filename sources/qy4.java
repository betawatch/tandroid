// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qy4 extends gla {
    public final /* synthetic */ byte a0;
    public final Object b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy4(Context context, lt0 lt0Var) {
        super(context, null);
        this.a0 = (byte) 2;
        this.c0 = lt0Var;
        this.b0 = new qg2((byte) 21);
    }

    @Override // gla
    public final boolean H() {
        switch (this.a0) {
            case 0:
            case 2:
                return false;
            case 1:
            default:
                return super.H();
        }
    }

    @Override // gla
    public final boolean I() {
        switch (this.a0) {
            case 0:
            case 2:
                return false;
            case 1:
            default:
                return super.I();
        }
    }

    @Override // gla
    public final void M(Drawable drawable) {
        switch (this.a0) {
            case 0:
                uy4 uy4Var = (uy4) this.c0;
                f25 c = uy4Var.l1.c(drawable);
                uy4Var.m1.a = c;
                b8a M0 = eve.M0((ave) this.b0);
                b8a b8aVar = uy4Var.o1;
                b8aVar.i(1).c.a(M0.i(1).c.b);
                b8aVar.i(2).c.a(M0.i(2).c.b);
                Bitmap bitmap = c instanceof j25 ? ((j25) c).f : null;
                if (bitmap != null) {
                    b8aVar.h(bitmap, ((j25) c).d);
                    if (drawable instanceof y72) {
                        drawable = ((y72) drawable).c(false);
                    }
                    boolean o = eve.I.o();
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.6f);
                    if (drawable instanceof gi7) {
                        pm.p2(colorMatrix, o ? 0.97f : 0.92f);
                        pm.h(colorMatrix, o ? 0.12f : -0.06f);
                    } else {
                        pm.p2(colorMatrix, o ? 0.9f : 0.84f);
                        pm.h(colorMatrix, o ? -0.04f : 0.06f);
                    }
                    b8aVar.f(1, colorMatrix, jq7.d4);
                    ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
                    pm.i(colorMatrix2, 0.26f);
                    pm.p2(colorMatrix2, 0.92f);
                    b8aVar.f(2, colorMatrix2, jq7.d4);
                    break;
                } else {
                    b8aVar.h(null, null);
                    b8aVar.f(1, null, jq7.d4);
                    b8aVar.f(2, null, jq7.d4);
                    break;
                }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        byte b = this.a0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                uy4 uy4Var = (uy4) obj;
                if (view != this.P) {
                    return super.drawChild(canvas, view, j);
                }
                f25 f25Var = uy4Var.m1.a;
                if (f25Var instanceof j25) {
                    j25 j25Var = (j25) f25Var;
                    int width = getWidth();
                    int height = getHeight();
                    j25Var.h = width;
                    j25Var.n = height;
                }
                uy4Var.m1.f(0.0f, 0.0f, getWidth(), getHeight(), canvas);
                return false;
            case 1:
            default:
                return super.drawChild(canvas, view, j);
            case 2:
                if (view != ((lt0) obj)) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), jq7.d4, 31);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.save();
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, pm.M(45.0f), getHeight());
                ((qg2) this.b0).l(canvas, rectF, 0, 1.0f);
                canvas.restore();
                canvas.restore();
                return drawChild;
        }
    }

    @Override // gla
    public final Drawable getNewDrawable() {
        switch (this.a0) {
            case 0:
                Drawable drawable = ((uy4) this.c0).x1;
                if (drawable == null) {
                    break;
                }
                break;
        }
        return super.getNewDrawable();
    }

    @Override // gla, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        sja sjaVar;
        byte b = this.a0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((uy4) obj).z0();
                break;
            case 1:
                FrameLayout frameLayout = (FrameLayout) this.b0;
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (passcodeActivity.w.getVisibility() == 8 || J() < pm.M(20.0f)) {
                    if (passcodeActivity.w.getVisibility() != 8) {
                        int measuredWidth = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight() - pm.M(230.0f);
                        frameLayout.layout(0, 0, measuredWidth, measuredHeight);
                    } else {
                        int measuredWidth2 = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight();
                        frameLayout.layout(0, 0, measuredWidth2, measuredHeight);
                    }
                } else if (passcodeActivity.w0()) {
                    int measuredWidth3 = getMeasuredWidth();
                    measuredHeight = J() + (getMeasuredHeight() - pm.M(230.0f));
                    frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
                } else {
                    int measuredWidth4 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight();
                    frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
                }
                sjaVar = ((e) passcodeActivity).simpleActionBar;
                View view = sjaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                passcodeActivity.w.layout(0, measuredHeight, getMeasuredWidth(), pm.M(230.0f) + measuredHeight);
                K();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        sja sjaVar;
        byte b = this.a0;
        Object obj = this.c0;
        switch (b) {
            case 1:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                ((FrameLayout) this.b0).measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((passcodeActivity.w.getVisibility() == 8 || J() >= pm.M(20.0f)) ? size2 : size2 - pm.M(230.0f), TLObject.FLAG_30));
                passcodeActivity.w.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(230.0f), TLObject.FLAG_30));
                sjaVar = ((e) passcodeActivity).simpleActionBar;
                View view = sjaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                    break;
                }
                break;
            case 2:
                super.onMeasure(i, i2);
                lt0 lt0Var = (lt0) obj;
                lt0Var.measure(View.MeasureSpec.makeMeasureSpec(pm.q.x, TLObject.FLAG_30), i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), lt0Var.getMeasuredHeight() + pm.M(24.0f));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qy4(Object obj, Context context, Object obj2, byte b) {
        super(context, null);
        this.a0 = b;
        this.c0 = obj;
        this.b0 = obj2;
    }
}
