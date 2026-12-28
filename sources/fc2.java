// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fc2 extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;
    public boolean c;
    public Object d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc2(y26 y26Var, Context context, boolean z) {
        super(context);
        this.a = (byte) 3;
        this.e = y26Var;
        this.b = new TextView[2];
        this.c = !z;
        setBackground(null);
        View view = new View(context);
        this.d = view;
        if (!z) {
            view.setBackground(sie.f(aje.xi, 4.0f));
        }
        addView(view, nqh.d(-1, -1.0f, 0, 16.0f, z ? 0.0f : 16.0f, 16.0f, 16.0f));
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
                cke.X(textViewArr[i], aje.Bi, null);
                ((TextView[]) this.b)[i].setTypeface(nm.o());
            } else {
                cke.X(textViewArr[i], aje.xi, null);
            }
            ((TextView[]) this.b)[i].setImportantForAccessibility(2);
            ((TextView[]) this.b)[i].setTextSize(1, 14.0f);
            ((TextView[]) this.b)[i].setPadding(0, 0, 0, this.c ? 0 : nm.M(13.0f));
            addView(((TextView[]) this.b)[i], nqh.d(-2, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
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
        ((y26) this.e).z1 = true;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(180L);
        animatorSet.setInterpolator(h63.g);
        Property property = View.ALPHA;
        Property property2 = View.TRANSLATION_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property, 1.0f, 0.0f), ObjectAnimator.ofFloat(textViewArr[0], (Property<TextView, Float>) property2, 0.0f, -nm.M(10.0f)), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property, 0.0f, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], (Property<TextView, Float>) property2, nm.M(10.0f), 0.0f));
        animatorSet.addListener(new ti4((Object) this, (byte) 18));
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
            case 6:
                iof iofVar = (iof) this.e;
                eof eofVar = iofVar.b;
                if (eofVar != null) {
                    eofVar.e(canvas, (float[]) iofVar.h.b);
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

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        boolean z;
        int i2;
        float f2;
        int i3 = 2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                TextPaint textPaint = (TextPaint) this.e;
                int v0 = aje.v0(null, aje.G6, false);
                int red = Color.red(v0);
                int green = Color.green(v0);
                int blue = Color.blue(v0);
                ec2 ec2Var = (ec2) this.d;
                ec2Var.b(aje.v0(null, aje.a7, false), aje.v0(null, aje.b7, false));
                RectF rectF = (RectF) this.b;
                rectF.set(nm.M(1.0f), nm.M(1.0f), getMeasuredWidth() - nm.M(1.0f), nm.M(73.0f));
                aje.V1.setColor(Color.argb((int) (ec2Var.getProgress() * 43.0f), red, green, blue));
                canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), aje.V1);
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), nm.M(74.0f));
                aje.q0.setColor(Color.argb((int) ((1.0f - ec2Var.getProgress()) * 31.0f), red, green, blue));
                canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), aje.q0);
                boolean z2 = this.c;
                String M0 = ki6.M0(z2 ? 2131752147 : 2131752148, null);
                int ceil = (int) Math.ceil(textPaint.measureText(M0));
                textPaint.setColor(aje.v0(null, aje.A6, false));
                canvas.drawText(M0, (getMeasuredWidth() - ceil) / 2, nm.M(96.0f), textPaint);
                int i5 = 0;
                while (i5 < i3) {
                    int M = nm.M(i5 == 0 ? 21.0f : 53.0f);
                    aje.q0.setColor(Color.argb(i5 == 0 ? 204 : 90, red, green, blue));
                    canvas.drawCircle(nm.M(22.0f), M, nm.M(11.0f), aje.q0);
                    int i6 = i4;
                    while (true) {
                        if (i6 < (z2 ? 3 : 2)) {
                            aje.q0.setColor(Color.argb(i6 == 0 ? 204 : 90, red, green, blue));
                            if (z2) {
                                float f3 = i6 * 7;
                                rectF.set(nm.M(41.0f), M - nm.M(8.3f - f3), getMeasuredWidth() - nm.M(i6 != 0 ? 48.0f : 72.0f), M - nm.M(5.3f - f3));
                                canvas.drawRoundRect(rectF, nm.O(1.5f), nm.O(1.5f), aje.q0);
                            } else {
                                int i7 = i6 * 10;
                                rectF.set(nm.M(41.0f), M - nm.M(7 - i7), getMeasuredWidth() - nm.M(i6 != 0 ? 48.0f : 72.0f), M - nm.M(3 - i7));
                                canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), aje.q0);
                            }
                            i6++;
                        }
                    }
                    i5++;
                    i3 = 2;
                    i4 = 0;
                }
                break;
            case 1:
                RectF rectF2 = (RectF) this.b;
                wl4 wl4Var = (wl4) this.e;
                int M2 = (wl4Var.q1 - wl4Var.u0) - nm.M(8.0f);
                getMeasuredHeight();
                int i8 = wl4Var.u0;
                int i9 = nm.m;
                int i10 = M2 + i9;
                if (this.c) {
                    int i11 = i9 << 1;
                    if (i10 + i8 < i11) {
                        i10 -= Math.min(i9, (i11 - i10) - i8);
                        f = 1.0f - Math.min(1.0f, (r3 << 1) / nm.m);
                    } else {
                        f = 1.0f;
                    }
                    int i12 = wl4Var.u0;
                    int i13 = i10 + i12;
                    int i14 = nm.m;
                    i = i13 < i14 ? Math.min(i14, (i14 - i10) - i12) : 0;
                } else {
                    i = 0;
                    f = 1.0f;
                }
                wl4Var.t0.setBounds(0, i10, getMeasuredWidth(), getMeasuredHeight());
                wl4Var.t0.draw(canvas);
                if (f != 1.0f) {
                    aje.q0.setColor(aje.v0(null, aje.b5, false));
                    rectF2.set(wl4Var.v0, wl4Var.u0 + i10, getMeasuredWidth() - wl4Var.v0, nm.M(24.0f) + wl4Var.u0 + i10);
                    canvas.drawRoundRect(rectF2, nm.M(12.0f) * f, nm.M(12.0f) * f, aje.q0);
                }
                if (i > 0) {
                    aje.q0.setColor(aje.v0(null, aje.b5, false));
                    canvas.drawRect(wl4Var.v0, nm.m - i, getMeasuredWidth() - wl4Var.v0, nm.m, aje.q0);
                }
                boolean z3 = i > nm.m / 2;
                Boolean bool = (Boolean) this.d;
                if (bool == null || bool.booleanValue() != z3) {
                    boolean z4 = nm.B(aje.u0(aje.b5, wl4Var.K0)) > 0.721f;
                    boolean z5 = nm.B(aje.s(aje.u0(aje.m8, wl4Var.K0), 855638016)) > 0.721f;
                    this.d = Boolean.valueOf(z3);
                    if (!z3) {
                        z4 = z5;
                    }
                    nm.s3(wl4Var.getWindow(), z4);
                    break;
                }
                break;
            case 2:
                RectF rectF3 = (RectF) this.b;
                b06 b06Var = (b06) this.e;
                int M3 = (b06Var.S1 - b06Var.u0) - nm.M(8.0f);
                int M4 = nm.M(36.0f) + getMeasuredHeight();
                int i15 = b06Var.u0;
                int i16 = nm.m;
                int i17 = M3 + i16;
                int i18 = (M4 + i15) - i16;
                if (this.c) {
                    z = true;
                    int i19 = i16 << 1;
                    if (i17 + i15 < i19) {
                        int min = Math.min(i16, (i19 - i17) - i15);
                        i17 -= min;
                        i18 += min;
                        f2 = 1.0f - Math.min(1.0f, (min << 1) / nm.m);
                    } else {
                        f2 = 1.0f;
                    }
                    int i20 = b06Var.u0;
                    int i21 = i17 + i20;
                    int i22 = nm.m;
                    i2 = i21 < i22 ? Math.min(i22, (i22 - i17) - i20) : 0;
                } else {
                    z = true;
                    i2 = 0;
                    f2 = 1.0f;
                }
                b06Var.t0.setBounds(0, i17, getMeasuredWidth(), nm.M(10.0f) + i18 + nm.n);
                b06Var.t0.draw(canvas);
                if (f2 != 1.0f) {
                    aje.q0.setColor(aje.v0(null, aje.b5, false));
                    rectF3.set(b06Var.v0, b06Var.u0 + i17, getMeasuredWidth() - b06Var.v0, nm.M(24.0f) + b06Var.u0 + i17);
                    canvas.drawRoundRect(rectF3, nm.M(12.0f) * f2, nm.M(12.0f) * f2, aje.q0);
                }
                if (i2 > 0) {
                    aje.q0.setColor(aje.v0(null, aje.b5, false));
                    canvas.drawRect(b06Var.v0, nm.m - i2, getMeasuredWidth() - b06Var.v0, nm.m, aje.q0);
                }
                boolean z6 = i2 > nm.m / 2 ? z : false;
                Boolean bool2 = (Boolean) this.d;
                if (bool2 == null || bool2.booleanValue() != z6) {
                    boolean z7 = nm.B(aje.u0(aje.b5, b06Var.K0)) > 0.721f ? z : false;
                    boolean z8 = nm.B(aje.s(aje.u0(aje.m8, b06Var.K0), 855638016)) > 0.721f ? z : false;
                    this.d = Boolean.valueOf(z6);
                    if (!z6) {
                        z7 = z8;
                    }
                    nm.s3(b06Var.getWindow(), z7);
                    break;
                }
                break;
            case 3:
            default:
                super.onDraw(canvas);
                break;
            case 4:
                RectF rectF4 = (RectF) this.b;
                zf8 zf8Var = (zf8) this.e;
                Paint paint = zf8Var.t1;
                int i23 = zf8Var.u1 - zf8Var.u0;
                int M5 = nm.M(30.0f) + getMeasuredHeight() + zf8Var.u0;
                float M6 = nm.M(12.0f);
                int i24 = zf8Var.u0;
                float min2 = ((float) (i23 + i24)) < M6 ? 1.0f - Math.min(1.0f, ((M6 - i23) - i24) / M6) : 1.0f;
                int i25 = nm.m;
                zf8Var.t0.setBounds(0, i23 + i25, getMeasuredWidth(), M5 - i25);
                zf8Var.t0.draw(canvas);
                if (min2 != 1.0f) {
                    paint.setColor(aje.u0(aje.b5, zf8Var.K0));
                    rectF4.set(zf8Var.v0, zf8Var.u0 + r4, getMeasuredWidth() - zf8Var.v0, nm.M(24.0f) + zf8Var.u0 + r4);
                    float f4 = M6 * min2;
                    canvas.drawRoundRect(rectF4, f4, f4, paint);
                }
                int u0 = aje.u0(aje.b5, zf8Var.K0);
                paint.setColor(Color.argb((int) (zf8Var.n1.getAlpha() * 255.0f), (int) (Color.red(u0) * 0.8f), (int) (Color.green(u0) * 0.8f), (int) (Color.blue(u0) * 0.8f)));
                canvas.drawRect(zf8Var.v0, 0.0f, getMeasuredWidth() - zf8Var.v0, nm.m, paint);
                break;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(RadioButton.class.getName());
                accessibilityNodeInfo.setChecked(((ec2) this.d).f);
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setContentDescription(ki6.M0(this.c ? 2131752147 : 2131752148, null));
                break;
            case 3:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                accessibilityNodeInfo.setClickable(true);
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                wl4 wl4Var = (wl4) this.e;
                if (motionEvent.getAction() != 0 || wl4Var.q1 == 0 || motionEvent.getY() >= wl4Var.q1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                wl4Var.dismiss();
                return true;
            case 2:
                b06 b06Var = (b06) this.e;
                if (motionEvent.getAction() != 0 || b06Var.S1 == 0 || motionEvent.getY() >= b06Var.S1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                b06Var.dismiss();
                return true;
            case 3:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 4:
                zf8 zf8Var = (zf8) this.e;
                if (motionEvent.getAction() != 0 || zf8Var.u1 == 0 || motionEvent.getY() >= zf8Var.u1 || zf8Var.n1.getAlpha() != 0.0f) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                zf8Var.dismiss();
                return true;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ((wl4) this.e).B0();
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                ((b06) this.e).E0();
                break;
            case 3:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 4:
                zf8 zf8Var = (zf8) this.e;
                zf8Var.s1 = true;
                super.onLayout(z, i, i2, i3, i4);
                zf8Var.s1 = false;
                zf8Var.A0(false);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                int size = View.MeasureSpec.getSize(i2);
                wl4 wl4Var = (wl4) this.e;
                ov ovVar = wl4Var.l1;
                wl4Var.r1 = true;
                int i3 = wl4Var.v0;
                setPadding(i3, nm.m, i3, 0);
                wl4Var.r1 = false;
                int b = (wl4Var.m1.b() * nm.M(48.0f)) + nm.M(48.0f);
                int i4 = wl4Var.u0;
                int i5 = b + i4 + nm.m;
                int i6 = size / 5;
                int i7 = ((double) i5) < ((double) i6) * 3.2d ? 0 : i6 << 1;
                if (i7 != 0 && i5 < size) {
                    i7 -= size - i5;
                }
                if (i7 != 0) {
                    i4 = i7;
                }
                if (ovVar.getPaddingTop() != i4) {
                    wl4Var.r1 = true;
                    ovVar.setPadding(nm.M(10.0f), i4, nm.M(10.0f), 0);
                    wl4Var.r1 = false;
                }
                this.c = i5 >= size;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(i5, size), TLObject.FLAG_30));
                break;
            case 2:
                int size2 = View.MeasureSpec.getSize(i2);
                b06 b06Var = (b06) this.e;
                b06Var.T1 = true;
                int i8 = b06Var.v0;
                setPadding(i8, nm.m, i8, 0);
                b06Var.T1 = false;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                this.c = true;
                break;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(this.c ? 80.0f : 50.0f), TLObject.FLAG_30));
                break;
            case 4:
                int size3 = View.MeasureSpec.getSize(i2);
                this.c = true;
                zf8 zf8Var = (zf8) this.e;
                wf8 wf8Var = zf8Var.l1;
                int i9 = zf8Var.v0;
                setPadding(i9, nm.m, i9, 0);
                this.c = false;
                int paddingTop = size3 - getPaddingTop();
                View.MeasureSpec.getSize(i);
                ((FrameLayout.LayoutParams) zf8Var.o1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                this.c = true;
                int M = nm.M(80.0f);
                mk4 mk4Var = zf8Var.k1;
                int i10 = ((zf8) mk4Var.a).x1;
                for (int i11 = 0; i11 < i10; i11++) {
                    ViewGroup C1 = mk4Var.C1((Activity) this.d, i11);
                    C1.measure(i, 0);
                    M += C1.getMeasuredHeight();
                }
                int i12 = M < paddingTop ? paddingTop - M : paddingTop / 5;
                if (wf8Var.getPaddingTop() != i12) {
                    wf8Var.getPaddingTop();
                    wf8Var.setPadding(0, i12, 0, 0);
                }
                this.c = false;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 6:
                super.onSizeChanged(i, i2, i3, i4);
                iof iofVar = (iof) this.e;
                iofVar.m0 = -1;
                iofVar.b(iofVar.g0, iofVar.j0);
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
                return !((wl4) this.e).L && super.onTouchEvent(motionEvent);
            case 2:
                return !((b06) this.e).L && super.onTouchEvent(motionEvent);
            case 3:
            default:
                return super.onTouchEvent(motionEvent);
            case 4:
                return !((zf8) this.e).L && super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 1:
                if (!((wl4) this.e).r1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 2:
                if (!((b06) this.e).T1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 3:
            default:
                super.requestLayout();
                break;
            case 4:
                if (!this.c) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc2(wl4 wl4Var, Activity activity) {
        super(activity);
        this.a = (byte) 1;
        this.e = wl4Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 5:
                super(context);
                this.c = true;
                setBackgroundColor(-15066598);
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 14.0f);
                textView.setTextColor(-1);
                textView.setGravity(17);
                textView.setBackground(aje.d0(-12763843, 0, -1));
                textView.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
                textView.setText(ki6.M0(2131752532, null).toUpperCase());
                textView.setTypeface(nm.o());
                addView(textView, nqh.e(-2, -1, 51));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(-1);
                textView2.setGravity(17);
                textView2.setBackgroundDrawable(aje.d0(-12763843, 0, -1));
                textView2.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
                textView2.setText(ki6.M0(2131745196, null).toUpperCase());
                textView2.setTypeface(nm.o());
                addView(textView2, nqh.e(-2, -1, 53));
                TextView textView3 = new TextView(context);
                this.e = textView3;
                textView3.setTypeface(nm.o());
                textView3.setTextSize(1, 13.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(17);
                textView3.setBackgroundResource(R.drawable.photobadge);
                textView3.setMinWidth(nm.M(23.0f));
                textView3.setPadding(nm.M(8.0f), 0, nm.M(8.0f), nm.M(1.0f));
                addView(textView3, nqh.d(-2, 23.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc2(b06 b06Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.e = b06Var;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc2(zf8 zf8Var, Activity activity, Activity activity2) {
        super(activity);
        this.a = (byte) 4;
        this.e = zf8Var;
        this.d = activity2;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc2(iof iofVar, Context context) {
        super(context);
        this.a = (byte) 6;
        this.e = iofVar;
        this.d = new Matrix();
        this.b = new float[8];
        setClipChildren(false);
        setClipToPadding(false);
    }
}
