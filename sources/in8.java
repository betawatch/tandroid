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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class in8 extends FrameLayout implements zhb, ka4 {
    public final jz1 H;
    public Integer I;
    public final zn0 a;
    public final zn0 b;
    public final wue c;
    public final l00 d;
    public im8 e;
    public final ImageView f;
    public final ImageView h;
    public kpa n;
    public final xg2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public in8(Context context, int i, View.OnClickListener onClickListener, wue wueVar) {
        super(context);
        float f;
        int i2;
        t43 t43Var = t43.h;
        this.a = new zn0(0, this, t43Var, 380L, false);
        this.b = new zn0(1, this, t43Var, 380L, false);
        this.c = wueVar;
        l00 l00Var = new l00(this, context, wueVar, (byte) 2);
        this.d = l00Var;
        final byte b = 1;
        l00Var.setAllowTextEntitiesIntersection(true);
        bwe.X(l00Var, ave.A6, wueVar);
        bwe.G(l00Var, ave.Rc, wueVar);
        bwe.D(l00Var, ave.B6, wueVar);
        l00Var.setTextSize(1, 16.0f);
        l00Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        l00Var.setBackground(null);
        l00Var.setImeOptions(l00Var.getImeOptions() | TLObject.FLAG_28);
        l00Var.setInputType(l00Var.getInputType() | TLObject.FLAG_14);
        l00Var.setPadding(pm.M(4.0f), pm.M(10.0f), pm.M(4.0f), pm.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = rf6.a0;
            addView(l00Var, g2i.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = ave.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            bwe.s(imageView, i4, wueVar, mode);
            addView(imageView, g2i.d(48, 48.0f, (rf6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = ave.Ei;
            rq9 d0 = ave.d0(ave.u0(i5, wueVar), 1, -1);
            xve M = bwe.M(i5);
            imageView2.setBackground(d0);
            bwe.j(imageView2, d0, null, M, wueVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            bwe.s(imageView2, i4, wueVar, mode);
            imageView2.setContentDescription(rf6.M0(2131751521, null));
            boolean z2 = rf6.a0;
            addView(imageView2, g2i.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            kpa kpaVar = new kpa(context);
            this.n = kpaVar;
            kpaVar.setTextSize(13);
            this.n.setGravity((rf6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = rf6.a0;
            addView(view, g2i.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            xg2 xg2Var = new xg2(21, wueVar, context);
            this.r = xg2Var;
            xg2Var.b(-1, i4, ave.e7);
            xg2Var.setContentDescription(rf6.M0(2131754791, null));
            xg2Var.setDrawUnchecked(true);
            xg2Var.a(true, false);
            xg2Var.setAlpha(0.0f);
            xg2Var.setDrawBackgroundAsArc(8);
            addView(xg2Var, g2i.d(48, 48.0f, (rf6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            xg2Var.setOnClickListener(new View.OnClickListener(this) { // from class: hn8
                public final /* synthetic */ in8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    in8 in8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (in8Var.r.getTag() != null) {
                                in8Var.i(in8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            in8Var.k(in8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = rf6.a0;
            addView(l00Var, g2i.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            jz1 jz1Var = new jz1(context);
            this.H = jz1Var;
            bwe.s(jz1Var, ave.g6, wueVar, PorterDuff.Mode.SRC_IN);
            jz1Var.j(hz1.e, false);
            int M2 = pm.M(9.5f);
            jz1Var.setPadding(M2, M2, M2, M2);
            jz1Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = rf6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(jz1Var, g2i.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = ave.Ei;
            rq9 d02 = ave.d0(ave.u0(i8, wueVar), 1, -1);
            xve M3 = bwe.M(i8);
            jz1Var.setBackground(d02);
            bwe.j(jz1Var, d02, null, M3, wueVar);
            jz1Var.setOnClickListener(new View.OnClickListener(this) { // from class: hn8
                public final /* synthetic */ in8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    in8 in8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (in8Var.r.getTag() != null) {
                                in8Var.i(in8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            in8Var.k(in8Var);
                            break;
                    }
                }
            });
            jz1Var.setContentDescription(rf6.M0(2131751119, null));
        }
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        jz1 jz1Var;
        if (i == 0) {
            xg2 xg2Var = this.r;
            if (xg2Var != null) {
                CheckBoxBase checkBoxBase = xg2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                xg2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (jz1Var = this.H) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        jz1Var.setScaleX(f5);
        jz1Var.setScaleY(f5);
        jz1Var.setAlpha(f4);
        jz1Var.setVisibility(f4 > 0.0f ? 0 : 8);
        kpa kpaVar = this.n;
        if (kpaVar != null && this.f == null && kpaVar.getVisibility() == 0) {
            im8 im8Var = this.e;
            kpa kpaVar2 = this.n;
            if (im8Var != null) {
                kpaVar2.setTranslationY(pm.M(36.0f));
            } else {
                kpaVar2.setTranslationY(pm.M(26.0f) * f4);
            }
        }
    }

    @Override // zhb
    public final boolean a() {
        return false;
    }

    public final im8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        im8 im8Var = new im8(getContext(), 38);
        this.e = im8Var;
        im8Var.setFocusable(false);
        im8 im8Var2 = this.e;
        int i = ave.Ei;
        wue wueVar = this.c;
        bwe.R(im8Var2, ave.d0(ave.u0(i, wueVar), 1, -1), null, bwe.M(i), wueVar);
        u8i.a(this.e);
        im8 im8Var3 = this.e;
        boolean z = rf6.a0;
        addView(im8Var3, g2i.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        jz1 jz1Var = this.H;
        if (jz1Var != null) {
            boolean z2 = rf6.a0;
            jz1Var.setLayoutParams(g2i.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        l00 l00Var = this.d;
        if (l00Var != null) {
            float f = (rf6.a0 ? ((ViewGroup.MarginLayoutParams) l00Var.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) l00Var.getLayoutParams()).leftMargin) / pm.p;
            int i2 = (jz1Var != null ? 70 : 19) + 24;
            boolean z3 = rf6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            l00Var.setLayoutParams(g2i.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    @Override // zhb
    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        kpa kpaVar = new kpa(getContext());
        this.n = kpaVar;
        kpaVar.setTextSize(13);
        this.n.setGravity((rf6.a0 ? 3 : 5) | 48);
        kpa kpaVar2 = this.n;
        boolean z = rf6.a0;
        addView(kpaVar2, g2i.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(in8 in8Var) {
        return false;
    }

    public xg2 getCheckBox() {
        return this.r;
    }

    @Override // zhb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // zhb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // zhb
    public Editable getEditText() {
        return this.d.getText();
    }

    public jz1 getEmojiButton() {
        return this.H;
    }

    @Override // zhb
    public CharSequence getFieldText() {
        l00 l00Var = this.d;
        if (l00Var.length() > 0) {
            return l00Var.getText();
        }
        return null;
    }

    @Override // zhb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public kpa getTextView2() {
        return this.n;
    }

    public void i(in8 in8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        xg2 xg2Var = this.r;
        if (z == (xg2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        xg2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            xg2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(xg2Var, (Property<xg2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        l00 l00Var = this.d;
        l00Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            l00Var.setSelection(l00Var.length());
        }
        l00Var.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xg2 xg2Var = this.r;
        if (xg2Var != null) {
            n(p(), false);
            xg2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = rf6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = pm.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i = pm.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ave.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        jz1 jz1Var;
        ImageView imageView;
        l00 l00Var;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            jz1Var = this.H;
            imageView = this.f;
            l00Var = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != l00Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == jz1Var) {
                    jz1Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
                    } else {
                        kpa kpaVar = this.n;
                        if (childAt == kpaVar) {
                            kpaVar.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30));
                        } else {
                            xg2 xg2Var = this.r;
                            if (childAt == xg2Var) {
                                xg2Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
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
        l00Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - pm.M(this.I != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : jz1Var != null ? ws7.Z1 : ws7.G1), TLObject.FLAG_30), 0);
        int measuredHeight = l00Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(pm.M(50.0f), l00Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        kpa kpaVar2 = this.n;
        if (kpaVar2 == null || this.y) {
            return;
        }
        kpaVar2.setAlpha(measuredHeight >= pm.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // zhb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        wue wueVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            bwe.s(imageView, i, wueVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            bwe.s(imageView2, i, wueVar, PorterDuff.Mode.MULTIPLY);
        }
        jz1 jz1Var = this.H;
        if (jz1Var != null) {
            bwe.s(jz1Var, i, wueVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        kpa kpaVar = this.n;
        if (kpaVar == null) {
            return;
        }
        kpaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.I = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(in8 in8Var) {
    }

    public void l(l00 l00Var) {
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }

    public void h(l00 l00Var, ActionMode actionMode) {
    }
}
