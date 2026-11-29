// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tb2 extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;
    public boolean c;
    public Object d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb2(xx5 xx5Var, Context context, boolean z) {
        super(context);
        this.a = (byte) 2;
        this.e = xx5Var;
        this.b = new TextView[2];
        this.c = !z;
        setBackground(null);
        View view = new View(context);
        this.d = view;
        if (!z) {
            view.setBackground(sqb.f(brb.Fi, 4.0f));
        }
        addView(view, dve.d(-1, -1.0f, 0, 16.0f, z ? 0.0f : 16.0f, 16.0f, 16.0f));
        for (int i = 0; i < 2; i++) {
            ((TextView[]) this.b)[i] = new TextView(context);
            ((TextView[]) this.b)[i].setFocusable(false);
            ((TextView[]) this.b)[i].setLines(1);
            ((TextView[]) this.b)[i].setSingleLine(true);
            ((TextView[]) this.b)[i].setGravity(1);
            ((TextView[]) this.b)[i].setEllipsize(TextUtils.TruncateAt.END);
            ((TextView[]) this.b)[i].setGravity(17);
            boolean z2 = this.c;
            TextView[] textViewArr = (TextView[]) this.b;
            if (z2) {
                asb.X(textViewArr[i], brb.Ji, null);
                ((TextView[]) this.b)[i].setTypeface(hm.o());
            } else {
                asb.X(textViewArr[i], brb.Fi, null);
            }
            ((TextView[]) this.b)[i].setImportantForAccessibility(2);
            ((TextView[]) this.b)[i].setTextSize(1, 14.0f);
            ((TextView[]) this.b)[i].setPadding(0, 0, 0, this.c ? 0 : hm.L(13.0f));
            addView(((TextView[]) this.b)[i], dve.d(-2, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
            if (i == 1) {
                ((TextView[]) this.b)[i].setAlpha(0.0f);
            }
        }
    }

    public final void a(String str, boolean z) {
        TextView[] textViewArr = (TextView[]) this.b;
        if (!z) {
            textViewArr[0].setText(str);
            return;
        }
        textViewArr[1].setText(str);
        ((xx5) this.e).A1 = true;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(180L);
        animatorSet.setInterpolator(r53.g);
        Property property = View.ALPHA;
        Property property2 = View.TRANSLATION_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property, 1.0f, 0.0f), ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property2, 0.0f, -hm.L(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property2, hm.L(10.0f), 0.0f));
        animatorSet.addListener(new zb5(this, (byte) 8));
        animatorSet.start();
    }

    public final void b() {
        boolean z = this.c;
        TextView textView = (TextView) this.b;
        ((TextView) this.e).setVisibility(8);
        textView.setTextColor(z ? -1 : -15095832);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 4:
                euc eucVar = (euc) this.e;
                auc aucVar = eucVar.b;
                if (aucVar != null) {
                    aucVar.e(canvas, (float[]) eucVar.h.b);
                }
                if (this.c) {
                    int save = canvas.save();
                    canvas.concat((Matrix) this.d);
                    super.dispatchDraw(canvas);
                    canvas.restoreToCount(save);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00df  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        boolean z;
        Boolean bool;
        int i2 = 2;
        switch (this.a) {
            case 0:
                TextPaint textPaint = (TextPaint) this.e;
                int w0 = brb.w0(null, brb.M6, false);
                int red = Color.red(w0);
                int green = Color.green(w0);
                int blue = Color.blue(w0);
                sb2 sb2Var = (sb2) this.d;
                sb2Var.b(brb.w0(null, brb.g7, false), brb.w0(null, brb.h7, false));
                RectF rectF = (RectF) this.b;
                rectF.set(hm.L(1.0f), hm.L(1.0f), getMeasuredWidth() - hm.L(1.0f), hm.L(73.0f));
                brb.X1.setColor(Color.argb((int) (sb2Var.getProgress() * 43.0f), red, green, blue));
                canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), brb.X1);
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), hm.L(74.0f));
                brb.s0.setColor(Color.argb((int) ((1.0f - sb2Var.getProgress()) * 31.0f), red, green, blue));
                canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), brb.s0);
                boolean z2 = this.c;
                String M0 = nd6.M0(z2 ? 2131752156 : 2131752157, null);
                int ceil = (int) Math.ceil(textPaint.measureText(M0));
                textPaint.setColor(brb.w0(null, brb.G6, false));
                canvas.drawText(M0, (getMeasuredWidth() - ceil) / 2, hm.L(96.0f), textPaint);
                int i3 = 0;
                while (i3 < i2) {
                    int L = hm.L(i3 == 0 ? 21.0f : 53.0f);
                    brb.s0.setColor(Color.argb(i3 == 0 ? 204 : 90, red, green, blue));
                    canvas.drawCircle(hm.L(22.0f), L, hm.L(11.0f), brb.s0);
                    int i4 = r8;
                    while (true) {
                        if (i4 < (z2 ? 3 : 2)) {
                            brb.s0.setColor(Color.argb(i4 == 0 ? 204 : 90, red, green, blue));
                            if (z2) {
                                float f2 = i4 * 7;
                                rectF.set(hm.L(41.0f), L - hm.L(8.3f - f2), getMeasuredWidth() - hm.L(i4 != 0 ? 48.0f : 72.0f), L - hm.L(5.3f - f2));
                                canvas.drawRoundRect(rectF, hm.N(1.5f), hm.N(1.5f), brb.s0);
                            } else {
                                int i5 = i4 * 10;
                                rectF.set(hm.L(41.0f), L - hm.L(7 - i5), getMeasuredWidth() - hm.L(i4 != 0 ? 48.0f : 72.0f), L - hm.L(3 - i5));
                                canvas.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), brb.s0);
                            }
                            i4++;
                        }
                    }
                    i3++;
                    i2 = 2;
                    r8 = 0;
                }
                break;
            case 1:
                RectF rectF2 = (RectF) this.b;
                gi4 gi4Var = (gi4) this.e;
                int L2 = (gi4Var.r1 - gi4Var.t0) - hm.L(8.0f);
                getMeasuredHeight();
                int i6 = gi4Var.t0;
                int i7 = hm.m;
                int i8 = L2 + i7;
                if (this.c) {
                    int i9 = i7 << 1;
                    if (i8 + i6 < i9) {
                        i8 -= Math.min(i7, (i9 - i8) - i6);
                        f = 1.0f - Math.min(1.0f, (r6 << 1) / hm.m);
                    } else {
                        f = 1.0f;
                    }
                    int i10 = gi4Var.t0;
                    int i11 = i8 + i10;
                    int i12 = hm.m;
                    if (i11 < i12) {
                        i = Math.min(i12, (i12 - i8) - i10);
                        gi4Var.s0.setBounds(0, i8, getMeasuredWidth(), getMeasuredHeight());
                        gi4Var.s0.draw(canvas);
                        if (f != 1.0f) {
                            brb.s0.setColor(brb.w0(null, brb.h5, false));
                            rectF2.set(gi4Var.u0, gi4Var.t0 + i8, getMeasuredWidth() - gi4Var.u0, hm.L(24.0f) + gi4Var.t0 + i8);
                            canvas.drawRoundRect(rectF2, hm.L(12.0f) * f, hm.L(12.0f) * f, brb.s0);
                        }
                        if (i > 0) {
                            brb.s0.setColor(brb.w0(null, brb.h5, false));
                            canvas.drawRect(gi4Var.u0, hm.m - i, getMeasuredWidth() - gi4Var.u0, hm.m, brb.s0);
                        }
                        z = i <= hm.m / 2;
                        bool = (Boolean) this.d;
                        if (bool != null || bool.booleanValue() != z) {
                            boolean z3 = hm.B(brb.v0(brb.h5, gi4Var.J0)) <= 0.721f;
                            r8 = hm.B(brb.v(brb.v0(brb.s8, gi4Var.J0), 855638016)) > 0.721f ? 1 : 0;
                            this.d = Boolean.valueOf(z);
                            boolean z4 = z3;
                            if (!z) {
                                z4 = r8;
                            }
                            hm.n3(gi4Var.getWindow(), z4);
                            break;
                        }
                    }
                } else {
                    f = 1.0f;
                }
                i = 0;
                gi4Var.s0.setBounds(0, i8, getMeasuredWidth(), getMeasuredHeight());
                gi4Var.s0.draw(canvas);
                if (f != 1.0f) {
                }
                if (i > 0) {
                }
                if (i <= hm.m / 2) {
                }
                bool = (Boolean) this.d;
                if (bool != null) {
                }
                if (hm.B(brb.v0(brb.h5, gi4Var.J0)) <= 0.721f) {
                }
                if (hm.B(brb.v(brb.v0(brb.s8, gi4Var.J0), 855638016)) > 0.721f) {
                }
                this.d = Boolean.valueOf(z);
                boolean z42 = z3;
                if (!z) {
                }
                hm.n3(gi4Var.getWindow(), z42);
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(RadioButton.class.getName());
                accessibilityNodeInfo.setChecked(((sb2) this.d).f);
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setContentDescription(nd6.M0(this.c ? 2131752156 : 2131752157, null));
                break;
            case 1:
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
            case 2:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                accessibilityNodeInfo.setClickable(true);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                gi4 gi4Var = (gi4) this.e;
                if (motionEvent.getAction() != 0 || gi4Var.r1 == 0 || motionEvent.getY() >= gi4Var.r1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                gi4Var.dismiss();
                return true;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ((gi4) this.e).G0();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                int size = View.MeasureSpec.getSize(i2);
                gi4 gi4Var = (gi4) this.e;
                fv fvVar = gi4Var.m1;
                gi4Var.s1 = true;
                int i3 = gi4Var.u0;
                setPadding(i3, hm.m, i3, 0);
                gi4Var.s1 = false;
                int b = (gi4Var.n1.b() * hm.L(48.0f)) + hm.L(48.0f);
                int i4 = gi4Var.t0;
                int i5 = b + i4 + hm.m;
                int i6 = size / 5;
                int i7 = ((double) i5) < ((double) i6) * 3.2d ? 0 : i6 << 1;
                if (i7 != 0 && i5 < size) {
                    i7 -= size - i5;
                }
                if (i7 != 0) {
                    i4 = i7;
                }
                if (fvVar.getPaddingTop() != i4) {
                    gi4Var.s1 = true;
                    fvVar.setPadding(hm.L(10.0f), i4, hm.L(10.0f), 0);
                    gi4Var.s1 = false;
                }
                this.c = i5 >= size;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(i5, size), TLObject.FLAG_30));
                break;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(this.c ? 80.0f : 50.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                super.onSizeChanged(i, i2, i3, i4);
                euc eucVar = (euc) this.e;
                eucVar.j0 = -1;
                eucVar.b(eucVar.d0, eucVar.g0);
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                return !((gi4) this.e).J && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 1:
                if (!((gi4) this.e).s1) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb2(gi4 gi4Var, Activity activity) {
        super(activity);
        this.a = (byte) 1;
        this.e = gi4Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                this.c = true;
                setBackgroundColor(-15066598);
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 14.0f);
                textView.setTextColor(-1);
                textView.setGravity(17);
                textView.setBackground(brb.f0(-12763843, 0, -1));
                textView.setPadding(hm.L(20.0f), 0, hm.L(20.0f), 0);
                textView.setText(nd6.M0(2131752538, null).toUpperCase());
                textView.setTypeface(hm.o());
                addView(textView, dve.e(-2, -1, 51));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(-1);
                textView2.setGravity(17);
                textView2.setBackgroundDrawable(brb.f0(-12763843, 0, -1));
                textView2.setPadding(hm.L(20.0f), 0, hm.L(20.0f), 0);
                textView2.setText(nd6.M0(2131745336, null).toUpperCase());
                textView2.setTypeface(hm.o());
                addView(textView2, dve.e(-2, -1, 53));
                TextView textView3 = new TextView(context);
                this.e = textView3;
                textView3.setTypeface(hm.o());
                textView3.setTextSize(1, 13.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(17);
                textView3.setBackgroundResource(R.drawable.photobadge);
                textView3.setMinWidth(hm.L(23.0f));
                textView3.setPadding(hm.L(8.0f), 0, hm.L(8.0f), hm.L(1.0f));
                addView(textView3, dve.d(-2, 23.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb2(euc eucVar, Context context) {
        super(context);
        this.a = (byte) 4;
        this.e = eucVar;
        this.d = new Matrix();
        this.b = new float[8];
        setClipChildren(false);
        setClipToPadding(false);
    }
}
