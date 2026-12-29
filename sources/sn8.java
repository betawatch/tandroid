// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class sn8 extends FrameLayout {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn8(nk5 nk5Var, Activity activity, int i, String str, CharSequence charSequence) {
        super(activity);
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        int i5;
        this.a = (byte) 9;
        boolean z = fj6.a0;
        ImageView imageView = new ImageView(getContext());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        int i6 = yle.A6;
        ane.x(this, mutate, i6, nk5Var.K0, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        if (z) {
            f = 0.0f;
            i2 = 5;
        } else {
            i2 = 3;
            f = 27.0f;
        }
        addView(imageView, euh.d(24, 24.0f, i2, f, 6.0f, z ? 27.0f : 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        textView.setText(str);
        sh4.w(textView, i6, nk5Var.K0, 1, 14.0f);
        if (z) {
            i3 = 5;
            f2 = 27.0f;
        } else {
            f2 = 68.0f;
            i3 = 3;
        }
        addView(textView, euh.d(-2, -2.0f, i3, f2, 0.0f, z ? 68.0f : 27.0f, 0.0f));
        od6 od6Var = new od6(getContext(), null);
        od6Var.setText(charSequence);
        od6Var.setTextSize(1, 14.0f);
        ane.X(od6Var, yle.yj, nk5Var.K0);
        ane.G(od6Var, yle.Rc, nk5Var.K0);
        od6Var.setLineSpacing(nm.M(2.0f), 1.0f);
        od6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        if (z) {
            i4 = 27;
            i5 = 5;
        } else {
            i4 = 68;
            i5 = 3;
        }
        addView(od6Var, euh.d(-2, -2.0f, i5, i4 - 4, 18.0f, (z ? 68 : 27) - 4, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 23:
                yle.c3.setBounds(0, 0, getMeasuredWidth(), yle.c3.getIntrinsicHeight());
                yle.c3.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            case 24:
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 2:
                return super.drawChild(canvas, view, j);
            case 15:
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 1:
            case 6:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 28:
                super.onAttachedToWindow();
                ((ViewGroup) getParent()).setClipChildren(false);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 3:
                int intrinsicHeight = yle.c3.getIntrinsicHeight();
                yle.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                yle.c3.draw(canvas);
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), yle.d2);
                break;
            case 13:
                canvas.drawLine(0.0f, nm.M(40.0f), getMeasuredWidth(), nm.M(40.0f), yle.h0);
                break;
            case 22:
                super.onDraw(canvas);
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, yle.h0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 18:
                getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 17:
                int childCount = getChildCount();
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < childCount; i7++) {
                    if (getChildAt(i7).getMeasuredWidth() + i5 > getMeasuredWidth()) {
                        i6 += getChildAt(i7).getMeasuredHeight();
                        i5 = 0;
                    }
                    getChildAt(i7).layout(i5, i6, getChildAt(i7).getMeasuredWidth() + i5, getChildAt(i7).getMeasuredHeight() + i6);
                    i5 += getChildAt(i7).getMeasuredWidth();
                }
                break;
            case 18:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 19:
                int childCount2 = getChildCount();
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < childCount2; i10++) {
                    if (getChildAt(i10).getVisibility() != 8) {
                        if (getChildAt(i10).getMeasuredWidth() + i8 > getMeasuredWidth()) {
                            i9 = y69.v(8.0f, getChildAt(i10).getMeasuredHeight(), i9);
                            i8 = 0;
                        }
                        getChildAt(i10).layout(i8, i9, getChildAt(i10).getMeasuredWidth() + i8, getChildAt(i10).getMeasuredHeight() + i9);
                        i8 = y69.v(16.0f, getChildAt(i10).getMeasuredWidth(), i8);
                    }
                }
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 5:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), nm.M(60.0f)), View.MeasureSpec.getMode(i2)));
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 15:
            case 16:
            case 18:
            case 22:
            case 23:
            case 24:
            default:
                super.onMeasure(i, i2);
                break;
            case 10:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(36.0f) + View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            case 11:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(240.0f), TLObject.FLAG_30));
                break;
            case 12:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(300.0f), View.MeasureSpec.getSize(i) - nm.M(32.0f)), TLObject.FLAG_31), i2);
                break;
            case 13:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f) + 1, TLObject.FLAG_30));
                break;
            case 14:
                super.onMeasure(i, i2);
                break;
            case 17:
                int size = View.MeasureSpec.getSize(i);
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
                int childCount = getChildCount();
                int measuredHeight = childCount > 0 ? getChildAt(0).getMeasuredHeight() : 0;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < childCount; i5++) {
                    if (getChildAt(i5).getMeasuredWidth() + i3 > size) {
                        i4 += getChildAt(i5).getMeasuredHeight();
                        i3 = 0;
                    }
                    i3 += getChildAt(i5).getMeasuredWidth();
                }
                setMeasuredDimension(getMeasuredWidth(), getChildCount() != 0 ? nm.M(16.0f) + measuredHeight + i4 : 0);
                break;
            case 19:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
                int childCount2 = getChildCount();
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                for (int i9 = 0; i9 < childCount2; i9++) {
                    if (getChildAt(i9).getVisibility() != 8) {
                        if (getChildAt(i9).getMeasuredWidth() + i7 > View.MeasureSpec.getSize(i)) {
                            i8 = y69.v(8.0f, getChildAt(i9).getMeasuredHeight(), i8);
                            i7 = 0;
                        }
                        i7 = y69.v(16.0f, getChildAt(i9).getMeasuredWidth(), i7);
                        i6 = getChildAt(i9).getMeasuredHeight() + i8;
                    }
                }
                setMeasuredDimension(getMeasuredWidth(), i6);
                break;
            case 20:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(60.0f), TLObject.FLAG_30));
                break;
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(60.0f), TLObject.FLAG_30));
                break;
            case 25:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
                break;
            case 26:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
                break;
            case 27:
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
                measureChildren(makeMeasureSpec, i2);
                int i10 = 0;
                while (r3 < getChildCount()) {
                    i10 = Math.max(i10, getChildAt(r3).getMeasuredHeight());
                    r3++;
                }
                super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30));
                break;
            case 28:
                View view = (View) getParent();
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - (view != null ? view.getPaddingRight() + view.getPaddingLeft() : 0), TLObject.FLAG_30), i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sn8(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn8(nk5 nk5Var, Context context, int i, String str, CharSequence charSequence) {
        super(context);
        float f;
        int i2;
        float f2;
        int i3;
        float f3;
        int i4;
        this.a = (byte) 8;
        boolean z = fj6.a0;
        ImageView imageView = new ImageView(getContext());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        int i5 = yle.A6;
        ane.x(this, mutate, i5, nk5Var.K0, PorterDuff.Mode.SRC_IN);
        imageView.setImageDrawable(mutate);
        if (z) {
            f = 0.0f;
            i2 = 5;
        } else {
            f = 24.0f;
            i2 = 3;
        }
        addView(imageView, euh.d(24, 24.0f, i2, f, 8.0f, z ? 24.0f : 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        textView.setText(str);
        sh4.w(textView, i5, nk5Var.K0, 1, 15.0f);
        if (z) {
            f2 = 12.0f;
            i3 = 5;
        } else {
            f2 = 66.0f;
            i3 = 3;
        }
        addView(textView, euh.d(-2, -2.0f, i3, f2, 0.0f, z ? 66.0f : 12.0f, 0.0f));
        od6 od6Var = new od6(getContext(), null);
        od6Var.setText(charSequence);
        od6Var.setTextSize(1, 14.0f);
        ane.X(od6Var, yle.yj, nk5Var.K0);
        ane.G(od6Var, yle.k6, nk5Var.K0);
        od6Var.setLineSpacing(nm.M(2.0f), 1.0f);
        od6Var.setBreakStrategy(0);
        if (z) {
            f3 = 12.0f;
            i4 = 5;
        } else {
            f3 = 66.0f;
            i4 = 3;
        }
        addView(od6Var, euh.d(-2, -2.0f, i4, f3, 21.0f, z ? 66.0f : 12.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn8(Context context) {
        super(context);
        this.a = (byte) 4;
        setPadding(nm.M(11.0f), nm.M(11.0f), nm.M(11.0f), nm.M(11.0f));
    }
}
