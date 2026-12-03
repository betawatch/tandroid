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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class fn8 extends FrameLayout implements ukb, ta4 {
    public final k02 E;
    public Integer F;
    public final dn0 a;
    public final dn0 b;
    public final stb c;
    public final pz d;
    public em8 e;
    public final ImageView f;
    public final ImageView h;
    public ura n;
    public final ei2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public fn8(Context context, int i, View.OnClickListener onClickListener, stb stbVar) {
        super(context);
        float f;
        int i2;
        k63 k63Var = k63.h;
        this.a = new dn0(0, this, k63Var, 380L, false);
        this.b = new dn0(1, this, k63Var, 380L, false);
        this.c = stbVar;
        pz pzVar = new pz(this, context, stbVar, (byte) 2);
        this.d = pzVar;
        final byte b = 1;
        pzVar.setAllowTextEntitiesIntersection(true);
        uub.X(pzVar, wtb.G6, stbVar);
        uub.G(pzVar, wtb.Xc, stbVar);
        uub.D(pzVar, wtb.H6, stbVar);
        pzVar.setTextSize(1, 16.0f);
        pzVar.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        pzVar.setBackground(null);
        pzVar.setImeOptions(pzVar.getImeOptions() | TLObject.FLAG_28);
        pzVar.setInputType(pzVar.getInputType() | TLObject.FLAG_14);
        pzVar.setPadding(pl.M(4.0f), pl.M(10.0f), pl.M(4.0f), pl.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = qf6.a0;
            addView(pzVar, sye.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = wtb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.s(imageView, i4, stbVar, mode);
            addView(imageView, sye.d(48, 48.0f, (qf6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = wtb.Mi;
            fg0 f0 = wtb.f0(wtb.v0(i5, stbVar), 1, -1);
            qub M = uub.M(i5);
            imageView2.setBackground(f0);
            uub.j(imageView2, f0, null, M, stbVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            uub.s(imageView2, i4, stbVar, mode);
            imageView2.setContentDescription(qf6.M0(2131751555, null));
            boolean z2 = qf6.a0;
            addView(imageView2, sye.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            ura uraVar = new ura(context);
            this.n = uraVar;
            uraVar.setTextSize(13);
            this.n.setGravity((qf6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = qf6.a0;
            addView(view, sye.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            ei2 ei2Var = new ei2(21, stbVar, context);
            this.r = ei2Var;
            ei2Var.b(-1, i4, wtb.k7);
            ei2Var.setContentDescription(qf6.M0(2131754791, null));
            ei2Var.setDrawUnchecked(true);
            ei2Var.a(true, false);
            ei2Var.setAlpha(0.0f);
            ei2Var.setDrawBackgroundAsArc(8);
            addView(ei2Var, sye.d(48, 48.0f, (qf6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ei2Var.setOnClickListener(new View.OnClickListener(this) { // from class: en8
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
            boolean z4 = qf6.a0;
            addView(pzVar, sye.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            k02 k02Var = new k02(context);
            this.E = k02Var;
            uub.s(k02Var, wtb.m6, stbVar, PorterDuff.Mode.SRC_IN);
            k02Var.j(i02.e, false);
            int M2 = pl.M(9.5f);
            k02Var.setPadding(M2, M2, M2, M2);
            k02Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = qf6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(k02Var, sye.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = wtb.Mi;
            fg0 f02 = wtb.f0(wtb.v0(i8, stbVar), 1, -1);
            qub M3 = uub.M(i8);
            k02Var.setBackground(f02);
            uub.j(k02Var, f02, null, M3, stbVar);
            k02Var.setOnClickListener(new View.OnClickListener(this) { // from class: en8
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
            k02Var.setContentDescription(qf6.M0(2131751153, null));
        }
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        k02 k02Var;
        if (i == 0) {
            ei2 ei2Var = this.r;
            if (ei2Var != null) {
                CheckBoxBase checkBoxBase = ei2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                ei2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (k02Var = this.E) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        k02Var.setScaleX(f5);
        k02Var.setScaleY(f5);
        k02Var.setAlpha(f4);
        k02Var.setVisibility(f4 > 0.0f ? 0 : 8);
        ura uraVar = this.n;
        if (uraVar != null && this.f == null && uraVar.getVisibility() == 0) {
            em8 em8Var = this.e;
            ura uraVar2 = this.n;
            if (em8Var != null) {
                uraVar2.setTranslationY(pl.M(36.0f));
            } else {
                uraVar2.setTranslationY(pl.M(26.0f) * f4);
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
        int i = wtb.Mi;
        stb stbVar = this.c;
        uub.R(em8Var2, wtb.f0(wtb.v0(i, stbVar), 1, -1), null, uub.M(i), stbVar);
        d5f.a(this.e);
        em8 em8Var3 = this.e;
        boolean z = qf6.a0;
        addView(em8Var3, sye.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        k02 k02Var = this.E;
        if (k02Var != null) {
            boolean z2 = qf6.a0;
            k02Var.setLayoutParams(sye.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        pz pzVar = this.d;
        if (pzVar != null) {
            float f = (qf6.a0 ? ((ViewGroup.MarginLayoutParams) pzVar.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) pzVar.getLayoutParams()).leftMargin) / pl.p;
            int i2 = (k02Var != null ? 70 : 19) + 24;
            boolean z3 = qf6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            pzVar.setLayoutParams(sye.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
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
        this.n.setGravity((qf6.a0 ? 3 : 5) | 48);
        ura uraVar2 = this.n;
        boolean z = qf6.a0;
        addView(uraVar2, sye.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(fn8 fn8Var) {
        return false;
    }

    public ei2 getCheckBox() {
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

    public k02 getEmojiButton() {
        return this.E;
    }

    @Override // ukb
    public CharSequence getFieldText() {
        pz pzVar = this.d;
        if (pzVar.length() > 0) {
            return pzVar.getText();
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
        ei2 ei2Var = this.r;
        if (z == (ei2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        ei2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            ei2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(ei2Var, (Property<ei2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        pz pzVar = this.d;
        pzVar.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            pzVar.setSelection(pzVar.length());
        }
        pzVar.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ei2 ei2Var = this.r;
        if (ei2Var != null) {
            n(p(), false);
            ei2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = qf6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = pl.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qf6.a0) {
                i = pl.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, wtb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        k02 k02Var;
        ImageView imageView;
        pz pzVar;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            k02Var = this.E;
            imageView = this.f;
            pzVar = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != pzVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == k02Var) {
                    k02Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
                    } else {
                        ura uraVar = this.n;
                        if (childAt == uraVar) {
                            uraVar.measure(View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(24.0f), TLObject.FLAG_30));
                        } else {
                            ei2 ei2Var = this.r;
                            if (childAt == ei2Var) {
                                ei2Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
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
        pzVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - pl.M(this.F != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : k02Var != null ? es7.Z1 : es7.F1), TLObject.FLAG_30), 0);
        int measuredHeight = pzVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(pl.M(50.0f), pzVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        ura uraVar2 = this.n;
        if (uraVar2 == null || this.y) {
            return;
        }
        uraVar2.setAlpha(measuredHeight >= pl.M(52.0f) ? 1.0f : 0.0f);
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
            uub.s(imageView, i, stbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            uub.s(imageView2, i, stbVar, PorterDuff.Mode.MULTIPLY);
        }
        k02 k02Var = this.E;
        if (k02Var != null) {
            uub.s(k02Var, i, stbVar, PorterDuff.Mode.SRC_IN);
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

    public void l(pz pzVar) {
    }

    @Override // ta4
    public final void G(float f, int i) {
    }

    public void h(pz pzVar, ActionMode actionMode) {
    }
}
