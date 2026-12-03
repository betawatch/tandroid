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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ec2 extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;
    public boolean c;
    public Object d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec2(xz5 xz5Var, Context context, boolean z) {
        super(context);
        this.a = (byte) 2;
        this.e = xz5Var;
        this.b = new TextView[2];
        this.c = !z;
        setBackground(null);
        View view = new View(context);
        this.d = view;
        if (!z) {
            view.setBackground(ntb.f(wtb.Fi, 4.0f));
        }
        addView(view, sye.d(-1, -1.0f, 0, 16.0f, z ? 0.0f : 16.0f, 16.0f, 16.0f));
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
                uub.X(textViewArr[i], wtb.Ji, null);
                ((TextView[]) this.b)[i].setTypeface(ol.o());
            } else {
                uub.X(textViewArr[i], wtb.Fi, null);
            }
            ((TextView[]) this.b)[i].setImportantForAccessibility(2);
            ((TextView[]) this.b)[i].setTextSize(1, 14.0f);
            ((TextView[]) this.b)[i].setPadding(0, 0, 0, this.c ? 0 : ol.M(13.0f));
            addView(((TextView[]) this.b)[i], sye.d(-2, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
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
        ((xz5) this.e).w1 = true;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(180L);
        animatorSet.setInterpolator(j63.g);
        Property property = View.ALPHA;
        Property property2 = View.TRANSLATION_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property, 1.0f, 0.0f), ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property2, 0.0f, -ol.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property2, ol.M(10.0f), 0.0f));
        animatorSet.addListener(new zd5((Object) this, (byte) 8));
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
                exc excVar = (exc) this.e;
                axc axcVar = excVar.b;
                if (axcVar != null) {
                    axcVar.e(canvas, (float[]) excVar.h.b);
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
                int w0 = wtb.w0(null, wtb.M6, false);
                int red = Color.red(w0);
                int green = Color.green(w0);
                int blue = Color.blue(w0);
                dc2 dc2Var = (dc2) this.d;
                dc2Var.b(wtb.w0(null, wtb.g7, false), wtb.w0(null, wtb.h7, false));
                RectF rectF = (RectF) this.b;
                rectF.set(ol.M(1.0f), ol.M(1.0f), getMeasuredWidth() - ol.M(1.0f), ol.M(73.0f));
                wtb.X1.setColor(Color.argb((int) (dc2Var.getProgress() * 43.0f), red, green, blue));
                canvas.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), wtb.X1);
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), ol.M(74.0f));
                wtb.s0.setColor(Color.argb((int) ((1.0f - dc2Var.getProgress()) * 31.0f), red, green, blue));
                canvas.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), wtb.s0);
                boolean z2 = this.c;
                String M0 = of6.M0(z2 ? 2131752180 : 2131752181, null);
                int ceil = (int) Math.ceil(textPaint.measureText(M0));
                textPaint.setColor(wtb.w0(null, wtb.G6, false));
                canvas.drawText(M0, (getMeasuredWidth() - ceil) / 2, ol.M(96.0f), textPaint);
                int i3 = 0;
                while (i3 < i2) {
                    int M = ol.M(i3 == 0 ? 21.0f : 53.0f);
                    wtb.s0.setColor(Color.argb(i3 == 0 ? 204 : 90, red, green, blue));
                    canvas.drawCircle(ol.M(22.0f), M, ol.M(11.0f), wtb.s0);
                    int i4 = r8;
                    while (true) {
                        if (i4 < (z2 ? 3 : 2)) {
                            wtb.s0.setColor(Color.argb(i4 == 0 ? 204 : 90, red, green, blue));
                            if (z2) {
                                float f2 = i4 * 7;
                                rectF.set(ol.M(41.0f), M - ol.M(8.3f - f2), getMeasuredWidth() - ol.M(i4 != 0 ? 48.0f : 72.0f), M - ol.M(5.3f - f2));
                                canvas.drawRoundRect(rectF, ol.O(1.5f), ol.O(1.5f), wtb.s0);
                            } else {
                                int i5 = i4 * 10;
                                rectF.set(ol.M(41.0f), M - ol.M(7 - i5), getMeasuredWidth() - ol.M(i4 != 0 ? 48.0f : 72.0f), M - ol.M(3 - i5));
                                canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), wtb.s0);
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
                vj4 vj4Var = (vj4) this.e;
                int M2 = (vj4Var.n1 - vj4Var.r0) - ol.M(8.0f);
                getMeasuredHeight();
                int i6 = vj4Var.r0;
                int i7 = ol.m;
                int i8 = M2 + i7;
                if (this.c) {
                    int i9 = i7 << 1;
                    if (i8 + i6 < i9) {
                        i8 -= Math.min(i7, (i9 - i8) - i6);
                        f = 1.0f - Math.min(1.0f, (r6 << 1) / ol.m);
                    } else {
                        f = 1.0f;
                    }
                    int i10 = vj4Var.r0;
                    int i11 = i8 + i10;
                    int i12 = ol.m;
                    if (i11 < i12) {
                        i = Math.min(i12, (i12 - i8) - i10);
                        vj4Var.q0.setBounds(0, i8, getMeasuredWidth(), getMeasuredHeight());
                        vj4Var.q0.draw(canvas);
                        if (f != 1.0f) {
                            wtb.s0.setColor(wtb.w0(null, wtb.h5, false));
                            rectF2.set(vj4Var.s0, vj4Var.r0 + i8, getMeasuredWidth() - vj4Var.s0, ol.M(24.0f) + vj4Var.r0 + i8);
                            canvas.drawRoundRect(rectF2, ol.M(12.0f) * f, ol.M(12.0f) * f, wtb.s0);
                        }
                        if (i > 0) {
                            wtb.s0.setColor(wtb.w0(null, wtb.h5, false));
                            canvas.drawRect(vj4Var.s0, ol.m - i, getMeasuredWidth() - vj4Var.s0, ol.m, wtb.s0);
                        }
                        z = i <= ol.m / 2;
                        bool = (Boolean) this.d;
                        if (bool != null || bool.booleanValue() != z) {
                            boolean z3 = ol.B(wtb.v0(wtb.h5, vj4Var.H0)) <= 0.721f;
                            r8 = ol.B(wtb.v(wtb.v0(wtb.s8, vj4Var.H0), 855638016)) > 0.721f ? 1 : 0;
                            this.d = Boolean.valueOf(z);
                            boolean z4 = z3;
                            if (!z) {
                                z4 = r8;
                            }
                            ol.o3(vj4Var.getWindow(), z4);
                            break;
                        }
                    }
                } else {
                    f = 1.0f;
                }
                i = 0;
                vj4Var.q0.setBounds(0, i8, getMeasuredWidth(), getMeasuredHeight());
                vj4Var.q0.draw(canvas);
                if (f != 1.0f) {
                }
                if (i > 0) {
                }
                if (i <= ol.m / 2) {
                }
                bool = (Boolean) this.d;
                if (bool != null) {
                }
                if (ol.B(wtb.v0(wtb.h5, vj4Var.H0)) <= 0.721f) {
                }
                if (ol.B(wtb.v(wtb.v0(wtb.s8, vj4Var.H0), 855638016)) > 0.721f) {
                }
                this.d = Boolean.valueOf(z);
                boolean z42 = z3;
                if (!z) {
                }
                ol.o3(vj4Var.getWindow(), z42);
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
                accessibilityNodeInfo.setChecked(((dc2) this.d).f);
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setContentDescription(of6.M0(this.c ? 2131752180 : 2131752181, null));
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
                vj4 vj4Var = (vj4) this.e;
                if (motionEvent.getAction() != 0 || vj4Var.n1 == 0 || motionEvent.getY() >= vj4Var.n1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                vj4Var.dismiss();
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
                ((vj4) this.e).A0();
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
                vj4 vj4Var = (vj4) this.e;
                ru ruVar = vj4Var.i1;
                vj4Var.o1 = true;
                int i3 = vj4Var.s0;
                setPadding(i3, ol.m, i3, 0);
                vj4Var.o1 = false;
                int b = (vj4Var.j1.b() * ol.M(48.0f)) + ol.M(48.0f);
                int i4 = vj4Var.r0;
                int i5 = b + i4 + ol.m;
                int i6 = size / 5;
                int i7 = ((double) i5) < ((double) i6) * 3.2d ? 0 : i6 << 1;
                if (i7 != 0 && i5 < size) {
                    i7 -= size - i5;
                }
                if (i7 != 0) {
                    i4 = i7;
                }
                if (ruVar.getPaddingTop() != i4) {
                    vj4Var.o1 = true;
                    ruVar.setPadding(ol.M(10.0f), i4, ol.M(10.0f), 0);
                    vj4Var.o1 = false;
                }
                this.c = i5 >= size;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(i5, size), TLObject.FLAG_30));
                break;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(this.c ? 80.0f : 50.0f), TLObject.FLAG_30));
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
                exc excVar = (exc) this.e;
                excVar.j0 = -1;
                excVar.b(excVar.d0, excVar.g0);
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
                return !((vj4) this.e).I && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 1:
                if (!((vj4) this.e).o1) {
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
    public ec2(vj4 vj4Var, Activity activity) {
        super(activity);
        this.a = (byte) 1;
        this.e = vj4Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec2(Context context, byte b) {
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
                textView.setBackground(wtb.f0(-12763843, 0, -1));
                textView.setPadding(ol.M(20.0f), 0, ol.M(20.0f), 0);
                textView.setText(of6.M0(2131752562, null).toUpperCase());
                textView.setTypeface(ol.o());
                addView(textView, sye.e(-2, -1, 51));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(-1);
                textView2.setGravity(17);
                textView2.setBackgroundDrawable(wtb.f0(-12763843, 0, -1));
                textView2.setPadding(ol.M(20.0f), 0, ol.M(20.0f), 0);
                textView2.setText(of6.M0(2131745355, null).toUpperCase());
                textView2.setTypeface(ol.o());
                addView(textView2, sye.e(-2, -1, 53));
                TextView textView3 = new TextView(context);
                this.e = textView3;
                textView3.setTypeface(ol.o());
                textView3.setTextSize(1, 13.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(17);
                textView3.setBackgroundResource(R.drawable.photobadge);
                textView3.setMinWidth(ol.M(23.0f));
                textView3.setPadding(ol.M(8.0f), 0, ol.M(8.0f), ol.M(1.0f));
                addView(textView3, sye.d(-2, 23.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec2(exc excVar, Context context) {
        super(context);
        this.a = (byte) 4;
        this.e = excVar;
        this.d = new Matrix();
        this.b = new float[8];
        setClipChildren(false);
        setClipToPadding(false);
    }
}
