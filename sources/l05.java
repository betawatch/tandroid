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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l05 extends cqa {
    public final /* synthetic */ byte a0;
    public final Object b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l05(Context context, ot0 ot0Var) {
        super(context, null);
        this.a0 = (byte) 2;
        this.c0 = ot0Var;
        this.b0 = new oh2((byte) 20);
    }

    @Override // cqa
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

    @Override // cqa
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

    @Override // cqa
    public final void M(Drawable drawable) {
        switch (this.a0) {
            case 0:
                q05 q05Var = (q05) this.c0;
                b45 c = q05Var.l1.c(drawable);
                q05Var.m1.a = c;
                oca M0 = ave.M0((wue) this.b0);
                oca ocaVar = q05Var.o1;
                ocaVar.i(1).c.a(M0.i(1).c.b);
                ocaVar.i(2).c.a(M0.i(2).c.b);
                Bitmap bitmap = c instanceof f45 ? ((f45) c).f : null;
                if (bitmap != null) {
                    ocaVar.h(bitmap, ((f45) c).d);
                    if (drawable instanceof p82) {
                        drawable = ((p82) drawable).c(false);
                    }
                    boolean o = ave.I.o();
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.6f);
                    if (drawable instanceof vk7) {
                        pm.p2(colorMatrix, o ? 0.97f : 0.92f);
                        pm.h(colorMatrix, o ? 0.12f : -0.06f);
                    } else {
                        pm.p2(colorMatrix, o ? 0.9f : 0.84f);
                        pm.h(colorMatrix, o ? -0.04f : 0.06f);
                    }
                    ocaVar.f(1, colorMatrix, ws7.d4);
                    ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
                    pm.i(colorMatrix2, 0.26f);
                    pm.p2(colorMatrix2, 0.92f);
                    ocaVar.f(2, colorMatrix2, ws7.d4);
                    break;
                } else {
                    ocaVar.h(null, null);
                    ocaVar.f(1, null, ws7.d4);
                    ocaVar.f(2, null, ws7.d4);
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
                q05 q05Var = (q05) obj;
                if (view != this.P) {
                    return super.drawChild(canvas, view, j);
                }
                b45 b45Var = q05Var.m1.a;
                if (b45Var instanceof f45) {
                    f45 f45Var = (f45) b45Var;
                    int width = getWidth();
                    int height = getHeight();
                    f45Var.h = width;
                    f45Var.n = height;
                }
                q05Var.m1.f(0.0f, 0.0f, getWidth(), getHeight(), canvas);
                return false;
            case 1:
            default:
                return super.drawChild(canvas, view, j);
            case 2:
                if (view != ((ot0) obj)) {
                    return super.drawChild(canvas, view, j);
                }
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ws7.d4, 31);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.save();
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, pm.M(45.0f), getHeight());
                ((oh2) this.b0).l(canvas, rectF, 0, 1.0f);
                canvas.restore();
                canvas.restore();
                return drawChild;
        }
    }

    @Override // cqa
    public final Drawable getNewDrawable() {
        switch (this.a0) {
            case 0:
                Drawable drawable = ((q05) this.c0).x1;
                if (drawable == null) {
                    break;
                }
                break;
        }
        return super.getNewDrawable();
    }

    @Override // cqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        poa poaVar;
        byte b = this.a0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((q05) obj).y0();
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
                } else if (passcodeActivity.v0()) {
                    int measuredWidth3 = getMeasuredWidth();
                    measuredHeight = J() + (getMeasuredHeight() - pm.M(230.0f));
                    frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
                } else {
                    int measuredWidth4 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight();
                    frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
                }
                poaVar = ((e) passcodeActivity).simpleActionBar;
                View view = poaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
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
        poa poaVar;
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
                poaVar = ((e) passcodeActivity).simpleActionBar;
                View view = poaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                    break;
                }
                break;
            case 2:
                super.onMeasure(i, i2);
                ot0 ot0Var = (ot0) obj;
                ot0Var.measure(View.MeasureSpec.makeMeasureSpec(pm.q.x, TLObject.FLAG_30), i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ot0Var.getMeasuredHeight() + pm.M(24.0f));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l05(Object obj, Context context, Object obj2, byte b) {
        super(context, null);
        this.a0 = b;
        this.c0 = obj;
        this.b0 = obj2;
    }
}
