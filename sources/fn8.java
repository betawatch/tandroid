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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class fn8 extends FrameLayout implements ukb, ta4 {
    public final j02 E;
    public Integer F;
    public final cn0 a;
    public final cn0 b;
    public final stb c;
    public final oz d;
    public em8 e;
    public final ImageView f;
    public final ImageView h;
    public ura n;
    public final di2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public fn8(Context context, int i, View.OnClickListener onClickListener, stb stbVar) {
        super(context);
        float f;
        int i2;
        j63 j63Var = j63.h;
        this.a = new cn0(0, this, j63Var, 380L, false);
        this.b = new cn0(1, this, j63Var, 380L, false);
        this.c = stbVar;
        oz ozVar = new oz(this, context, stbVar, (byte) 2);
        this.d = ozVar;
        final byte b = 1;
        ozVar.setAllowTextEntitiesIntersection(true);
        vub.X(ozVar, xtb.G6, stbVar);
        vub.G(ozVar, xtb.Xc, stbVar);
        vub.D(ozVar, xtb.H6, stbVar);
        ozVar.setTextSize(1, 16.0f);
        ozVar.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        ozVar.setBackground(null);
        ozVar.setImeOptions(ozVar.getImeOptions() | TLObject.FLAG_28);
        ozVar.setInputType(ozVar.getInputType() | TLObject.FLAG_14);
        ozVar.setPadding(ol.M(4.0f), ol.M(10.0f), ol.M(4.0f), ol.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = pf6.a0;
            addView(ozVar, tye.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = xtb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            vub.s(imageView, i4, stbVar, mode);
            addView(imageView, tye.d(48, 48.0f, (pf6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = xtb.Mi;
            eg0 f0 = xtb.f0(xtb.v0(i5, stbVar), 1, -1);
            rub M = vub.M(i5);
            imageView2.setBackground(f0);
            vub.j(imageView2, f0, null, M, stbVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            vub.s(imageView2, i4, stbVar, mode);
            imageView2.setContentDescription(pf6.M0(2131751555, null));
            boolean z2 = pf6.a0;
            addView(imageView2, tye.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            ura uraVar = new ura(context);
            this.n = uraVar;
            uraVar.setTextSize(13);
            this.n.setGravity((pf6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = pf6.a0;
            addView(view, tye.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            di2 di2Var = new di2(21, stbVar, context);
            this.r = di2Var;
            di2Var.b(-1, i4, xtb.k7);
            di2Var.setContentDescription(pf6.M0(2131754791, null));
            di2Var.setDrawUnchecked(true);
            di2Var.a(true, false);
            di2Var.setAlpha(0.0f);
            di2Var.setDrawBackgroundAsArc(8);
            addView(di2Var, tye.d(48, 48.0f, (pf6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            di2Var.setOnClickListener(new View.OnClickListener(this) { // from class: en8
                public final /* synthetic */ fn8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    fn8 fn8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (fn8Var.r.getTag() != null) {
                                fn8Var.i(fn8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            fn8Var.k(fn8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = pf6.a0;
            addView(ozVar, tye.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            j02 j02Var = new j02(context);
            this.E = j02Var;
            vub.s(j02Var, xtb.m6, stbVar, PorterDuff.Mode.SRC_IN);
            j02Var.j(h02.e, false);
            int M2 = ol.M(9.5f);
            j02Var.setPadding(M2, M2, M2, M2);
            j02Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = pf6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(j02Var, tye.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = xtb.Mi;
            eg0 f02 = xtb.f0(xtb.v0(i8, stbVar), 1, -1);
            rub M3 = vub.M(i8);
            j02Var.setBackground(f02);
            vub.j(j02Var, f02, null, M3, stbVar);
            j02Var.setOnClickListener(new View.OnClickListener(this) { // from class: en8
                public final /* synthetic */ fn8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    fn8 fn8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (fn8Var.r.getTag() != null) {
                                fn8Var.i(fn8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            fn8Var.k(fn8Var);
                            break;
                    }
                }
            });
            j02Var.setContentDescription(pf6.M0(2131751153, null));
        }
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        j02 j02Var;
        if (i == 0) {
            di2 di2Var = this.r;
            if (di2Var != null) {
                CheckBoxBase checkBoxBase = di2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                di2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (j02Var = this.E) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        j02Var.setScaleX(f5);
        j02Var.setScaleY(f5);
        j02Var.setAlpha(f4);
        j02Var.setVisibility(f4 > 0.0f ? 0 : 8);
        ura uraVar = this.n;
        if (uraVar != null && this.f == null && uraVar.getVisibility() == 0) {
            em8 em8Var = this.e;
            ura uraVar2 = this.n;
            if (em8Var != null) {
                uraVar2.setTranslationY(ol.M(36.0f));
            } else {
                uraVar2.setTranslationY(ol.M(26.0f) * f4);
            }
        }
    }

    @Override // ukb
    public final boolean a() {
        return false;
    }

    public final em8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        em8 em8Var = new em8(getContext(), 38);
        this.e = em8Var;
        em8Var.setFocusable(false);
        em8 em8Var2 = this.e;
        int i = xtb.Mi;
        stb stbVar = this.c;
        vub.R(em8Var2, xtb.f0(xtb.v0(i, stbVar), 1, -1), null, vub.M(i), stbVar);
        e5f.a(this.e);
        em8 em8Var3 = this.e;
        boolean z = pf6.a0;
        addView(em8Var3, tye.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        j02 j02Var = this.E;
        if (j02Var != null) {
            boolean z2 = pf6.a0;
            j02Var.setLayoutParams(tye.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        oz ozVar = this.d;
        if (ozVar != null) {
            float f = (pf6.a0 ? ((ViewGroup.MarginLayoutParams) ozVar.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) ozVar.getLayoutParams()).leftMargin) / ol.p;
            int i2 = (j02Var != null ? 70 : 19) + 24;
            boolean z3 = pf6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            ozVar.setLayoutParams(tye.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    @Override // ukb
    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        ura uraVar = new ura(getContext());
        this.n = uraVar;
        uraVar.setTextSize(13);
        this.n.setGravity((pf6.a0 ? 3 : 5) | 48);
        ura uraVar2 = this.n;
        boolean z = pf6.a0;
        addView(uraVar2, tye.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(fn8 fn8Var) {
        return false;
    }

    public di2 getCheckBox() {
        return this.r;
    }

    @Override // ukb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // ukb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // ukb
    public Editable getEditText() {
        return this.d.getText();
    }

    public j02 getEmojiButton() {
        return this.E;
    }

    @Override // ukb
    public CharSequence getFieldText() {
        oz ozVar = this.d;
        if (ozVar.length() > 0) {
            return ozVar.getText();
        }
        return null;
    }

    @Override // ukb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public ura getTextView2() {
        return this.n;
    }

    public void i(fn8 fn8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        di2 di2Var = this.r;
        if (z == (di2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        di2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            di2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(di2Var, (Property<di2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        oz ozVar = this.d;
        ozVar.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            ozVar.setSelection(ozVar.length());
        }
        ozVar.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        di2 di2Var = this.r;
        if (di2Var != null) {
            n(p(), false);
            di2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = pf6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = ol.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (pf6.a0) {
                i = ol.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, xtb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        j02 j02Var;
        ImageView imageView;
        oz ozVar;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            j02Var = this.E;
            imageView = this.f;
            ozVar = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != ozVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == j02Var) {
                    j02Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30));
                    } else {
                        ura uraVar = this.n;
                        if (childAt == uraVar) {
                            uraVar.measure(View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), TLObject.FLAG_30));
                        } else {
                            di2 di2Var = this.r;
                            if (childAt == di2Var) {
                                di2Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30));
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
        ozVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - ol.M(this.F != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : j02Var != null ? es7.Z1 : es7.F1), TLObject.FLAG_30), 0);
        int measuredHeight = ozVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(ol.M(50.0f), ozVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        ura uraVar2 = this.n;
        if (uraVar2 == null || this.y) {
            return;
        }
        uraVar2.setAlpha(measuredHeight >= ol.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // ukb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        stb stbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            vub.s(imageView, i, stbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            vub.s(imageView2, i, stbVar, PorterDuff.Mode.MULTIPLY);
        }
        j02 j02Var = this.E;
        if (j02Var != null) {
            vub.s(j02Var, i, stbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        ura uraVar = this.n;
        if (uraVar == null) {
            return;
        }
        uraVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(fn8 fn8Var) {
    }

    public void l(oz ozVar) {
    }

    @Override // ta4
    public final void G(float f, int i) {
    }

    public void h(oz ozVar, ActionMode actionMode) {
    }
}
