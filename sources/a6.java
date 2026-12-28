// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a6 extends FrameLayout {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(Context context, int i, String str, CharSequence charSequence, wie wieVar) {
        super(context);
        this.a = (byte) 5;
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = aje.A6;
        cke.s(imageView, i2, wieVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        addView(imageView, nqh.d(24, 24.0f, 51, 0.0f, 5.0f, 18.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, nqh.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        kd6 kd6Var = new kd6(context, null);
        kd6Var.setTypeface(nm.o());
        kd6Var.setTextSize(1, 14.0f);
        cke.X(kd6Var, i2, wieVar);
        int i3 = aje.Rc;
        cke.G(kd6Var, i3, wieVar);
        kd6Var.setText(str);
        linearLayout.addView(kd6Var, nqh.t(-1, -2, 55, 0, 0, 0, 2));
        kd6 kd6Var2 = new kd6(context, null);
        kd6Var2.setTextSize(1, 14.0f);
        cke.X(kd6Var2, aje.s6, wieVar);
        cke.G(kd6Var2, i3, wieVar);
        kd6Var2.setText(charSequence);
        linearLayout.addView(kd6Var2, nqh.t(-1, -2, 55, 0, 0, 0, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 28:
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
            case 16:
                return false;
            case 19:
                if (getAlpha() <= 0.95f) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                int intrinsicHeight = aje.c3.getIntrinsicHeight();
                aje.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                aje.c3.draw(canvas);
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), aje.d2);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 20:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null && pe2.W(sharedInstance.getChat())) {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ki6.M0(2131742912, null)));
                    break;
                } else {
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ki6.M0(2131742795, null)));
                    break;
                }
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
            case 15:
                break;
            case 26:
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
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            default:
                super.onMeasure(i, i2);
                break;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
                break;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), nm.M(325.0f)), View.MeasureSpec.getMode(i)), i2);
                break;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
                break;
            case 8:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(58.0f), TLObject.FLAG_30));
                break;
            case 9:
                super.onMeasure(i, i2);
                break;
            case 10:
                super.onMeasure(i, i2);
                break;
            case 11:
                super.onMeasure(i, i2);
                break;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
                break;
            case 13:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(12.0f), TLObject.FLAG_30));
                break;
            case 14:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(86.0f), TLObject.FLAG_30));
                break;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                break;
            case 18:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(120.0f), TLObject.FLAG_30));
                break;
            case 24:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 22:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 21:
                super.setTranslationY(f);
                setPadding(0, 0, (int) f, 0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(int i, Context context, String str) {
        super(context);
        this.a = (byte) 25;
        setPadding(0, nm.M(7.0f), 0, nm.M(7.0f));
        ImageView l = rh4.l(context, i);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = aje.d5;
        cke.s(l, i2, null, PorterDuff.Mode.MULTIPLY);
        boolean z = ki6.a0;
        addView(l, nqh.d(24, 24.0f, (z ? 5 : 3) | 16, z ? 0.0f : 22.0f, 0.0f, z ? 22.0f : 0.0f, 0.0f));
        TextView textView = new TextView(context);
        cke.X(textView, i2, null);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(ki6.a0 ? 5 : 3);
        textView.setText(str);
        boolean z2 = ki6.a0;
        addView(textView, nqh.d(-1, -2.0f, 23, z2 ? 0.0f : 61.0f, 0.0f, z2 ? 61.0f : 0.0f, 0.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a6(Context context, byte b) {
        super(context);
        this.a = b;
    }

    private final void a(boolean z, int i, int i2, int i3, int i4) {
    }

    private final void b(boolean z, int i, int i2, int i3, int i4) {
    }
}
