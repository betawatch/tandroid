// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Property;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class ms8 extends FrameLayout implements lrb, nb4 {
    public final i02 E;
    public Integer F;
    public final mn0 a;
    public final mn0 b;
    public final k0c c;
    public final b00 d;
    public lr8 e;
    public final ImageView f;
    public final ImageView h;
    public xxa n;
    public final yi2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public ms8(Context context, int i, View.OnClickListener onClickListener, k0c k0cVar) {
        super(context);
        float f;
        int i2;
        a73 a73Var = a73.h;
        this.a = new mn0(0, this, a73Var, 380L, false);
        this.b = new mn0(1, this, a73Var, 380L, false);
        this.c = k0cVar;
        b00 b00Var = new b00(this, context, k0cVar, (byte) 2);
        this.d = b00Var;
        final byte b = 1;
        b00Var.setAllowTextEntitiesIntersection(true);
        r1c.X(b00Var, p0c.A6, k0cVar);
        r1c.G(b00Var, p0c.Rc, k0cVar);
        r1c.D(b00Var, p0c.B6, k0cVar);
        b00Var.setTextSize(1, 16.0f);
        b00Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        b00Var.setBackground(null);
        b00Var.setImeOptions(b00Var.getImeOptions() | TLObject.FLAG_28);
        b00Var.setInputType(b00Var.getInputType() | TLObject.FLAG_14);
        b00Var.setPadding(bm.M(4.0f), bm.M(10.0f), bm.M(4.0f), bm.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = wi6.a0;
            addView(b00Var, n6f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = p0c.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            r1c.s(imageView, i4, k0cVar, mode);
            addView(imageView, n6f.d(48, 48.0f, (wi6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = p0c.Ei;
            tx9 d0 = p0c.d0(p0c.u0(i5, k0cVar), 1, -1);
            n1c M = r1c.M(i5);
            imageView2.setBackground(d0);
            r1c.j(imageView2, d0, null, M, k0cVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            r1c.s(imageView2, i4, k0cVar, mode);
            imageView2.setContentDescription(wi6.M0(2131751554, null));
            boolean z2 = wi6.a0;
            addView(imageView2, n6f.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            xxa xxaVar = new xxa(context);
            this.n = xxaVar;
            xxaVar.setTextSize(13);
            this.n.setGravity((wi6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = wi6.a0;
            addView(view, n6f.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            yi2 yi2Var = new yi2(21, k0cVar, context);
            this.r = yi2Var;
            yi2Var.b(-1, i4, p0c.e7);
            yi2Var.setContentDescription(wi6.M0(2131754791, null));
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(true, false);
            yi2Var.setAlpha(0.0f);
            yi2Var.setDrawBackgroundAsArc(8);
            addView(yi2Var, n6f.d(48, 48.0f, (wi6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            yi2Var.setOnClickListener(new View.OnClickListener(this) { // from class: ls8
                public final /* synthetic */ ms8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    ms8 ms8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (ms8Var.r.getTag() != null) {
                                ms8Var.i(ms8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            ms8Var.k(ms8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = wi6.a0;
            addView(b00Var, n6f.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            i02 i02Var = new i02(context);
            this.E = i02Var;
            r1c.s(i02Var, p0c.g6, k0cVar, PorterDuff.Mode.SRC_IN);
            i02Var.j(g02.e, false);
            int M2 = bm.M(9.5f);
            i02Var.setPadding(M2, M2, M2, M2);
            i02Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = wi6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(i02Var, n6f.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = p0c.Ei;
            tx9 d02 = p0c.d0(p0c.u0(i8, k0cVar), 1, -1);
            n1c M3 = r1c.M(i8);
            i02Var.setBackground(d02);
            r1c.j(i02Var, d02, null, M3, k0cVar);
            i02Var.setOnClickListener(new View.OnClickListener(this) { // from class: ls8
                public final /* synthetic */ ms8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    ms8 ms8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (ms8Var.r.getTag() != null) {
                                ms8Var.i(ms8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            ms8Var.k(ms8Var);
                            break;
                    }
                }
            });
            i02Var.setContentDescription(wi6.M0(2131751152, null));
        }
    }

    @Override // lrb
    public final boolean a() {
        return false;
    }

    public final lr8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        lr8 lr8Var = new lr8(getContext(), 38);
        this.e = lr8Var;
        lr8Var.setFocusable(false);
        lr8 lr8Var2 = this.e;
        int i = p0c.Ei;
        k0c k0cVar = this.c;
        r1c.R(lr8Var2, p0c.d0(p0c.u0(i, k0cVar), 1, -1), null, r1c.M(i), k0cVar);
        bdf.a(this.e);
        lr8 lr8Var3 = this.e;
        boolean z = wi6.a0;
        addView(lr8Var3, n6f.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        i02 i02Var = this.E;
        if (i02Var != null) {
            boolean z2 = wi6.a0;
            i02Var.setLayoutParams(n6f.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        b00 b00Var = this.d;
        if (b00Var != null) {
            float f = (wi6.a0 ? ((ViewGroup.MarginLayoutParams) b00Var.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) b00Var.getLayoutParams()).leftMargin) / bm.p;
            int i2 = (i02Var != null ? 70 : 19) + 24;
            boolean z3 = wi6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            b00Var.setLayoutParams(n6f.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    @Override // lrb
    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        xxa xxaVar = new xxa(getContext());
        this.n = xxaVar;
        xxaVar.setTextSize(13);
        this.n.setGravity((wi6.a0 ? 3 : 5) | 48);
        xxa xxaVar2 = this.n;
        boolean z = wi6.a0;
        addView(xxaVar2, n6f.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(ms8 ms8Var) {
        return false;
    }

    public yi2 getCheckBox() {
        return this.r;
    }

    @Override // lrb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // lrb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // lrb
    public Editable getEditText() {
        return this.d.getText();
    }

    public i02 getEmojiButton() {
        return this.E;
    }

    @Override // lrb
    public CharSequence getFieldText() {
        b00 b00Var = this.d;
        if (b00Var.length() > 0) {
            return b00Var.getText();
        }
        return null;
    }

    @Override // lrb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public xxa getTextView2() {
        return this.n;
    }

    public void i(ms8 ms8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        yi2 yi2Var = this.r;
        if (z == (yi2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        yi2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            yi2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(yi2Var, (Property<yi2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        b00 b00Var = this.d;
        b00Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            b00Var.setSelection(b00Var.length());
        }
        b00Var.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yi2 yi2Var = this.r;
        if (yi2Var != null) {
            n(p(), false);
            yi2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = wi6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = bm.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (wi6.a0) {
                i = bm.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, p0c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        i02 i02Var;
        ImageView imageView;
        b00 b00Var;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            i02Var = this.E;
            imageView = this.f;
            b00Var = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != b00Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == i02Var) {
                    i02Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                    } else {
                        xxa xxaVar = this.n;
                        if (childAt == xxaVar) {
                            xxaVar.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30));
                        } else {
                            yi2 yi2Var = this.r;
                            if (childAt == yi2Var) {
                                yi2Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                            } else {
                                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                if (layoutParams != null) {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                } else {
                                    childAt.measure(i, i2);
                                }
                            }
                        }
                    }
                }
            }
            i3++;
        }
        b00Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - bm.M(this.F != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : i02Var != null ? xw7.Z1 : xw7.G1), TLObject.FLAG_30), 0);
        int measuredHeight = b00Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(bm.M(50.0f), b00Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        xxa xxaVar2 = this.n;
        if (xxaVar2 == null || this.y) {
            return;
        }
        xxaVar2.setAlpha(measuredHeight >= bm.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // lrb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        k0c k0cVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            r1c.s(imageView, i, k0cVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            r1c.s(imageView2, i, k0cVar, PorterDuff.Mode.MULTIPLY);
        }
        i02 i02Var = this.E;
        if (i02Var != null) {
            r1c.s(i02Var, i, k0cVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        xxa xxaVar = this.n;
        if (xxaVar == null) {
            return;
        }
        xxaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        i02 i02Var;
        if (i == 0) {
            yi2 yi2Var = this.r;
            if (yi2Var != null) {
                CheckBoxBase checkBoxBase = yi2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                yi2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (i02Var = this.E) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        i02Var.setScaleX(f5);
        i02Var.setScaleY(f5);
        i02Var.setAlpha(f4);
        i02Var.setVisibility(f4 > 0.0f ? 0 : 8);
        xxa xxaVar = this.n;
        if (xxaVar != null && this.f == null && xxaVar.getVisibility() == 0) {
            lr8 lr8Var = this.e;
            xxa xxaVar2 = this.n;
            if (lr8Var != null) {
                xxaVar2.setTranslationY(bm.M(36.0f));
            } else {
                xxaVar2.setTranslationY(bm.M(26.0f) * f4);
            }
        }
    }

    public void j(boolean z) {
    }

    public void k(ms8 ms8Var) {
    }

    public void l(b00 b00Var) {
    }

    public void h(b00 b00Var, ActionMode actionMode) {
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
