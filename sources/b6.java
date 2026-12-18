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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class b6 extends FrameLayout {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(Context context, int i, String str, CharSequence charSequence, f6c f6cVar) {
        super(context);
        this.a = (byte) 4;
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = j6c.A6;
        m7c.s(imageView, i2, f6cVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        addView(imageView, zdf.d(24, 24.0f, 51, 0.0f, 5.0f, 18.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, zdf.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        mi6 mi6Var = new mi6(context, null);
        mi6Var.setTypeface(cm.o());
        mi6Var.setTextSize(1, 14.0f);
        m7c.X(mi6Var, i2, f6cVar);
        int i3 = j6c.Rc;
        m7c.G(mi6Var, i3, f6cVar);
        mi6Var.setText(str);
        linearLayout.addView(mi6Var, zdf.t(-1, -2, 55, 0, 0, 0, 2));
        mi6 mi6Var2 = new mi6(context, null);
        mi6Var2.setTextSize(1, 14.0f);
        m7c.X(mi6Var2, j6c.s6, f6cVar);
        m7c.G(mi6Var2, i3, f6cVar);
        mi6Var2.setText(charSequence);
        linearLayout.addView(mi6Var2, zdf.t(-1, -2, 55, 0, 0, 0, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 24:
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
            case 14:
                return false;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 28:
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 27:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                int intrinsicHeight = j6c.c3.getIntrinsicHeight();
                j6c.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                j6c.c3.draw(canvas);
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), j6c.d2);
                break;
            case 29:
                int intrinsicHeight2 = j6c.c3.getIntrinsicHeight();
                j6c.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight2);
                j6c.c3.draw(canvas);
                canvas.drawRect(0.0f, intrinsicHeight2, getMeasuredWidth(), getMeasuredHeight(), j6c.d2);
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
            case 13:
                break;
            case 22:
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
            case 5:
            case 14:
            case 15:
            case 17:
            case 18:
            case 19:
            case 21:
            case 22:
            case 23:
            case 24:
            default:
                super.onMeasure(i, i2);
                break;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30));
                break;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30));
                break;
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), cm.M(325.0f)), View.MeasureSpec.getMode(i)), i2);
                break;
            case 6:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(58.0f), TLObject.FLAG_30));
                break;
            case 7:
                super.onMeasure(i, i2);
                break;
            case 8:
                super.onMeasure(i, i2);
                break;
            case 9:
                super.onMeasure(i, i2);
                break;
            case 10:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            case 11:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(12.0f), TLObject.FLAG_30));
                break;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(86.0f), TLObject.FLAG_30));
                break;
            case 13:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(120.0f), TLObject.FLAG_30));
                break;
            case 20:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
                break;
            case 25:
                super.onMeasure(i, i2);
                setPivotY(getMeasuredHeight());
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 18:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 17:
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
        this.a = (byte) 21;
        setPadding(0, cm.M(7.0f), 0, cm.M(7.0f));
        ImageView l = nk4.l(context, i);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = j6c.d5;
        m7c.s(l, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z = on6.a0;
        addView(l, zdf.d(24, 24.0f, (z ? 5 : 3) | 16, z ? 0.0f : 22.0f, 0.0f, z ? 22.0f : 0.0f, 0.0f));
        TextView textView = new TextView(context);
        m7c.X(textView, i2, null);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(on6.a0 ? 5 : 3);
        textView.setText(str);
        boolean z2 = on6.a0;
        addView(textView, zdf.d(-1, -2.0f, 23, z2 ? 0.0f : 61.0f, 0.0f, z2 ? 61.0f : 0.0f, 0.0f));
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
