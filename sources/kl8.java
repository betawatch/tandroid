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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class kl8 extends FrameLayout implements vib, d94 {
    public final lz1 E;
    public Integer F;
    public final fm0 a;
    public final fm0 b;
    public final trb c;
    public final py d;
    public jk8 e;
    public final ImageView f;
    public final ImageView h;
    public xpa n;
    public final yg2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public kl8(Context context, int i, View.OnClickListener onClickListener, trb trbVar) {
        super(context);
        float f;
        int i2;
        v43 v43Var = v43.h;
        this.a = new fm0(0, this, v43Var, 380L, false);
        this.b = new fm0(1, this, v43Var, 380L, false);
        this.c = trbVar;
        py pyVar = new py(this, context, trbVar, (byte) 2);
        this.d = pyVar;
        final byte b = 1;
        pyVar.setAllowTextEntitiesIntersection(true);
        vsb.X(pyVar, xrb.G6, trbVar);
        vsb.G(pyVar, xrb.Xc, trbVar);
        vsb.D(pyVar, xrb.H6, trbVar);
        pyVar.setTextSize(1, 16.0f);
        pyVar.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        pyVar.setBackground(null);
        pyVar.setImeOptions(pyVar.getImeOptions() | TLObject.FLAG_28);
        pyVar.setInputType(pyVar.getInputType() | TLObject.FLAG_14);
        pyVar.setPadding(hl.M(4.0f), hl.M(10.0f), hl.M(4.0f), hl.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = xd6.a0;
            addView(pyVar, rwe.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = xrb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            vsb.s(imageView, i4, trbVar, mode);
            addView(imageView, rwe.d(48, 48.0f, (xd6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = xrb.Mi;
            hf0 f0 = xrb.f0(xrb.v0(i5, trbVar), 1, -1);
            rsb M = vsb.M(i5);
            imageView2.setBackground(f0);
            vsb.j(imageView2, f0, null, M, trbVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            vsb.s(imageView2, i4, trbVar, mode);
            imageView2.setContentDescription(xd6.M0(2131751555, null));
            boolean z2 = xd6.a0;
            addView(imageView2, rwe.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            xpa xpaVar = new xpa(context);
            this.n = xpaVar;
            xpaVar.setTextSize(13);
            this.n.setGravity((xd6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = xd6.a0;
            addView(view, rwe.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            yg2 yg2Var = new yg2(21, trbVar, context);
            this.r = yg2Var;
            yg2Var.b(-1, i4, xrb.k7);
            yg2Var.setContentDescription(xd6.M0(2131754791, null));
            yg2Var.setDrawUnchecked(true);
            yg2Var.a(true, false);
            yg2Var.setAlpha(0.0f);
            yg2Var.setDrawBackgroundAsArc(8);
            addView(yg2Var, rwe.d(48, 48.0f, (xd6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            yg2Var.setOnClickListener(new View.OnClickListener(this) { // from class: jl8
                public final /* synthetic */ kl8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    kl8 kl8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (kl8Var.r.getTag() != null) {
                                kl8Var.i(kl8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            kl8Var.k(kl8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = xd6.a0;
            addView(pyVar, rwe.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            lz1 lz1Var = new lz1(context);
            this.E = lz1Var;
            vsb.s(lz1Var, xrb.m6, trbVar, PorterDuff.Mode.SRC_IN);
            lz1Var.j(jz1.e, false);
            int M2 = hl.M(9.5f);
            lz1Var.setPadding(M2, M2, M2, M2);
            lz1Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = xd6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(lz1Var, rwe.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = xrb.Mi;
            hf0 f02 = xrb.f0(xrb.v0(i8, trbVar), 1, -1);
            rsb M3 = vsb.M(i8);
            lz1Var.setBackground(f02);
            vsb.j(lz1Var, f02, null, M3, trbVar);
            lz1Var.setOnClickListener(new View.OnClickListener(this) { // from class: jl8
                public final /* synthetic */ kl8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    kl8 kl8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (kl8Var.r.getTag() != null) {
                                kl8Var.i(kl8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            kl8Var.k(kl8Var);
                            break;
                    }
                }
            });
            lz1Var.setContentDescription(xd6.M0(2131751153, null));
        }
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        lz1 lz1Var;
        if (i == 0) {
            yg2 yg2Var = this.r;
            if (yg2Var != null) {
                CheckBoxBase checkBoxBase = yg2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                yg2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (lz1Var = this.E) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        lz1Var.setScaleX(f5);
        lz1Var.setScaleY(f5);
        lz1Var.setAlpha(f4);
        lz1Var.setVisibility(f4 > 0.0f ? 0 : 8);
        xpa xpaVar = this.n;
        if (xpaVar != null && this.f == null && xpaVar.getVisibility() == 0) {
            jk8 jk8Var = this.e;
            xpa xpaVar2 = this.n;
            if (jk8Var != null) {
                xpaVar2.setTranslationY(hl.M(36.0f));
            } else {
                xpaVar2.setTranslationY(hl.M(26.0f) * f4);
            }
        }
    }

    @Override // vib
    public final boolean a() {
        return false;
    }

    public final jk8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        jk8 jk8Var = new jk8(getContext(), 38);
        this.e = jk8Var;
        jk8Var.setFocusable(false);
        jk8 jk8Var2 = this.e;
        int i = xrb.Mi;
        trb trbVar = this.c;
        vsb.R(jk8Var2, xrb.f0(xrb.v0(i, trbVar), 1, -1), null, vsb.M(i), trbVar);
        c3f.a(this.e);
        jk8 jk8Var3 = this.e;
        boolean z = xd6.a0;
        addView(jk8Var3, rwe.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        lz1 lz1Var = this.E;
        if (lz1Var != null) {
            boolean z2 = xd6.a0;
            lz1Var.setLayoutParams(rwe.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        py pyVar = this.d;
        if (pyVar != null) {
            float f = (xd6.a0 ? ((ViewGroup.MarginLayoutParams) pyVar.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) pyVar.getLayoutParams()).leftMargin) / hl.p;
            int i2 = (lz1Var != null ? 70 : 19) + 24;
            boolean z3 = xd6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            pyVar.setLayoutParams(rwe.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    @Override // vib
    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        xpa xpaVar = new xpa(getContext());
        this.n = xpaVar;
        xpaVar.setTextSize(13);
        this.n.setGravity((xd6.a0 ? 3 : 5) | 48);
        xpa xpaVar2 = this.n;
        boolean z = xd6.a0;
        addView(xpaVar2, rwe.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(kl8 kl8Var) {
        return false;
    }

    public yg2 getCheckBox() {
        return this.r;
    }

    @Override // vib
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // vib
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // vib
    public Editable getEditText() {
        return this.d.getText();
    }

    public lz1 getEmojiButton() {
        return this.E;
    }

    @Override // vib
    public CharSequence getFieldText() {
        py pyVar = this.d;
        if (pyVar.length() > 0) {
            return pyVar.getText();
        }
        return null;
    }

    @Override // vib
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public xpa getTextView2() {
        return this.n;
    }

    public void i(kl8 kl8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        yg2 yg2Var = this.r;
        if (z == (yg2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        yg2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            yg2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(yg2Var, (Property<yg2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        py pyVar = this.d;
        pyVar.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            pyVar.setSelection(pyVar.length());
        }
        pyVar.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yg2 yg2Var = this.r;
        if (yg2Var != null) {
            n(p(), false);
            yg2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = xd6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = hl.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xd6.a0) {
                i = hl.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, xrb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        lz1 lz1Var;
        ImageView imageView;
        py pyVar;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            lz1Var = this.E;
            imageView = this.f;
            pyVar = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != pyVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == lz1Var) {
                    lz1Var.measure(View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), TLObject.FLAG_30));
                    } else {
                        xpa xpaVar = this.n;
                        if (childAt == xpaVar) {
                            xpaVar.measure(View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(24.0f), TLObject.FLAG_30));
                        } else {
                            yg2 yg2Var = this.r;
                            if (childAt == yg2Var) {
                                yg2Var.measure(View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), TLObject.FLAG_30));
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
        pyVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - hl.M(this.F != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : lz1Var != null ? lq7.Z1 : lq7.F1), TLObject.FLAG_30), 0);
        int measuredHeight = pyVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(hl.M(50.0f), pyVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        xpa xpaVar2 = this.n;
        if (xpaVar2 == null || this.y) {
            return;
        }
        xpaVar2.setAlpha(measuredHeight >= hl.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // vib
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        trb trbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            vsb.s(imageView, i, trbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            vsb.s(imageView2, i, trbVar, PorterDuff.Mode.MULTIPLY);
        }
        lz1 lz1Var = this.E;
        if (lz1Var != null) {
            vsb.s(lz1Var, i, trbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        xpa xpaVar = this.n;
        if (xpaVar == null) {
            return;
        }
        xpaVar.l(str, false);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(kl8 kl8Var) {
    }

    public void l(py pyVar) {
    }

    @Override // d94
    public final void X(float f, int i) {
    }

    public void h(py pyVar, ActionMode actionMode) {
    }
}
