// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b6 extends FrameLayout {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(Context context, int i, String str, CharSequence charSequence, bqd bqdVar) {
        super(context);
        this.a = (byte) 5;
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = fqd.A6;
        hrd.s(imageView, i2, bqdVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        addView(imageView, hyg.d(24, 24.0f, 51, 0.0f, 5.0f, 18.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, hyg.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        nj6 nj6Var = new nj6(context, null);
        nj6Var.setTypeface(an.o());
        nj6Var.setTextSize(1, 14.0f);
        hrd.X(nj6Var, i2, bqdVar);
        int i3 = fqd.Rc;
        hrd.G(nj6Var, i3, bqdVar);
        nj6Var.setText(str);
        linearLayout.addView(nj6Var, hyg.t(-1, -2, 55, 0, 0, 0, 2));
        nj6 nj6Var2 = new nj6(context, null);
        nj6Var2.setTextSize(1, 14.0f);
        hrd.X(nj6Var2, fqd.s6, bqdVar);
        hrd.G(nj6Var2, i3, bqdVar);
        nj6Var2.setText(charSequence);
        linearLayout.addView(nj6Var2, hyg.t(-1, -2, 55, 0, 0, 0, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 25:
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 15:
                return false;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 29:
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 28:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                int intrinsicHeight = fqd.c3.getIntrinsicHeight();
                fqd.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                fqd.c3.draw(canvas);
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), fqd.d2);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
            case 14:
                break;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                if (getParent() instanceof View) {
                    float min = Math.min(((View) getParent()).getHeight() / getHeight(), 1.0f);
                    setPivotX(getWidth() / 2.0f);
                    setPivotY(((FrameLayout.LayoutParams) getLayoutParams()).gravity == 17 ? getHeight() / 2.0f : 0.0f);
                    setScaleX(min);
                    setScaleY(min);
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                break;
            case 1:
            case 3:
            case 6:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 22:
            case 23:
            case 24:
            case 25:
            default:
                super.onMeasure(i, i2);
                break;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
                break;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), an.M(325.0f)), View.MeasureSpec.getMode(i)), i2);
                break;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(58.0f), TLObject.FLAG_30));
                break;
            case 8:
                super.onMeasure(i, i2);
                break;
            case 9:
                super.onMeasure(i, i2);
                break;
            case 10:
                super.onMeasure(i, i2);
                break;
            case 11:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            case 12:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(12.0f), TLObject.FLAG_30));
                break;
            case 13:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(86.0f), TLObject.FLAG_30));
                break;
            case 14:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                break;
            case 17:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(120.0f), TLObject.FLAG_30));
                break;
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
                break;
            case 26:
                super.onMeasure(i, i2);
                setPivotY(getMeasuredHeight());
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 19:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 18:
                super.setTranslationY(f);
                setPadding(0, 0, (int) f, 0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(int i, Context context, String str) {
        super(context);
        this.a = (byte) 22;
        setPadding(0, an.M(7.0f), 0, an.M(7.0f));
        ImageView l = jl4.l(context, i);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = fqd.d5;
        hrd.s(l, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z = oo6.a0;
        addView(l, hyg.d(24, 24.0f, (z ? 5 : 3) | 16, z ? 0.0f : 22.0f, 0.0f, z ? 22.0f : 0.0f, 0.0f));
        TextView textView = new TextView(context);
        hrd.X(textView, i2, null);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(oo6.a0 ? 5 : 3);
        textView.setText(str);
        boolean z2 = oo6.a0;
        addView(textView, hyg.d(-1, -2.0f, 23, z2 ? 0.0f : 61.0f, 0.0f, z2 ? 61.0f : 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b6(Context context, byte b) {
        super(context);
        this.a = b;
    }

    private final void a(boolean z, int i, int i2, int i3, int i4) {
    }

    private final void b(boolean z, int i, int i2, int i3, int i4) {
    }
}
