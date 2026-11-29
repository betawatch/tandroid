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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class lk8 extends FrameLayout implements yhb, v94 {
    public final h02 E;
    public Integer F;
    public final fn0 a;
    public final fn0 b;
    public final wqb c;
    public final pz d;
    public kj8 e;
    public final ImageView f;
    public final ImageView h;
    public yoa n;
    public final vh2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public lk8(Context context, int i, View.OnClickListener onClickListener, wqb wqbVar) {
        super(context);
        float f;
        int i2;
        r53 r53Var = r53.h;
        this.a = new fn0(0, this, r53Var, 380L, false);
        this.b = new fn0(1, this, r53Var, 380L, false);
        this.c = wqbVar;
        pz pzVar = new pz(this, context, wqbVar, (byte) 2);
        this.d = pzVar;
        final byte b = 1;
        pzVar.setAllowTextEntitiesIntersection(true);
        asb.X(pzVar, brb.G6, wqbVar);
        asb.G(pzVar, brb.Xc, wqbVar);
        asb.D(pzVar, brb.H6, wqbVar);
        pzVar.setTextSize(1, 16.0f);
        pzVar.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        pzVar.setBackground(null);
        pzVar.setImeOptions(pzVar.getImeOptions() | TLObject.FLAG_28);
        pzVar.setInputType(pzVar.getInputType() | TLObject.FLAG_14);
        pzVar.setPadding(hm.L(4.0f), hm.L(10.0f), hm.L(4.0f), hm.L(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = nd6.a0;
            addView(pzVar, dve.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = brb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            asb.s(imageView, i4, wqbVar, mode);
            addView(imageView, dve.d(48, 48.0f, (nd6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = brb.Mi;
            hg0 f0 = brb.f0(brb.v0(i5, wqbVar), 1, -1);
            wrb M = asb.M(i5);
            imageView2.setBackground(f0);
            asb.j(imageView2, f0, null, M, wqbVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            asb.s(imageView2, i4, wqbVar, mode);
            imageView2.setContentDescription(nd6.M0(2131751531, null));
            boolean z2 = nd6.a0;
            addView(imageView2, dve.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            yoa yoaVar = new yoa(context);
            this.n = yoaVar;
            yoaVar.setTextSize(13);
            this.n.setGravity((nd6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = nd6.a0;
            addView(view, dve.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            vh2 vh2Var = new vh2(21, wqbVar, context);
            this.r = vh2Var;
            vh2Var.b(-1, i4, brb.k7);
            vh2Var.setContentDescription(nd6.M0(2131754791, null));
            vh2Var.setDrawUnchecked(true);
            vh2Var.a(true, false);
            vh2Var.setAlpha(0.0f);
            vh2Var.setDrawBackgroundAsArc(8);
            addView(vh2Var, dve.d(48, 48.0f, (nd6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            vh2Var.setOnClickListener(new View.OnClickListener(this) { // from class: kk8
                public final /* synthetic */ lk8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    lk8 lk8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (lk8Var.r.getTag() != null) {
                                lk8Var.i(lk8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            lk8Var.k(lk8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = nd6.a0;
            addView(pzVar, dve.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            h02 h02Var = new h02(context);
            this.E = h02Var;
            asb.s(h02Var, brb.m6, wqbVar, PorterDuff.Mode.SRC_IN);
            h02Var.j(f02.e, false);
            int L = hm.L(9.5f);
            h02Var.setPadding(L, L, L, L);
            h02Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = nd6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(h02Var, dve.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = brb.Mi;
            hg0 f02 = brb.f0(brb.v0(i8, wqbVar), 1, -1);
            wrb M2 = asb.M(i8);
            h02Var.setBackground(f02);
            asb.j(h02Var, f02, null, M2, wqbVar);
            h02Var.setOnClickListener(new View.OnClickListener(this) { // from class: kk8
                public final /* synthetic */ lk8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    lk8 lk8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (lk8Var.r.getTag() != null) {
                                lk8Var.i(lk8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            lk8Var.k(lk8Var);
                            break;
                    }
                }
            });
            h02Var.setContentDescription(nd6.M0(2131751129, null));
        }
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        h02 h02Var;
        if (i == 0) {
            vh2 vh2Var = this.r;
            if (vh2Var != null) {
                CheckBoxBase checkBoxBase = vh2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                vh2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (h02Var = this.E) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        h02Var.setScaleX(f5);
        h02Var.setScaleY(f5);
        h02Var.setAlpha(f4);
        h02Var.setVisibility(f4 > 0.0f ? 0 : 8);
        yoa yoaVar = this.n;
        if (yoaVar != null && this.f == null && yoaVar.getVisibility() == 0) {
            kj8 kj8Var = this.e;
            yoa yoaVar2 = this.n;
            if (kj8Var != null) {
                yoaVar2.setTranslationY(hm.L(36.0f));
            } else {
                yoaVar2.setTranslationY(hm.L(26.0f) * f4);
            }
        }
    }

    @Override // yhb
    public final boolean a() {
        return false;
    }

    public final kj8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        kj8 kj8Var = new kj8(getContext(), 38);
        this.e = kj8Var;
        kj8Var.setFocusable(false);
        kj8 kj8Var2 = this.e;
        int i = brb.Mi;
        wqb wqbVar = this.c;
        asb.R(kj8Var2, brb.f0(brb.v0(i, wqbVar), 1, -1), null, asb.M(i), wqbVar);
        s1f.a(this.e);
        kj8 kj8Var3 = this.e;
        boolean z = nd6.a0;
        addView(kj8Var3, dve.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        h02 h02Var = this.E;
        if (h02Var != null) {
            boolean z2 = nd6.a0;
            h02Var.setLayoutParams(dve.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        pz pzVar = this.d;
        if (pzVar != null) {
            float f = (nd6.a0 ? ((ViewGroup.MarginLayoutParams) pzVar.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) pzVar.getLayoutParams()).leftMargin) / hm.p;
            int i2 = (h02Var != null ? 70 : 19) + 24;
            boolean z3 = nd6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            pzVar.setLayoutParams(dve.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    @Override // yhb
    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        yoa yoaVar = new yoa(getContext());
        this.n = yoaVar;
        yoaVar.setTextSize(13);
        this.n.setGravity((nd6.a0 ? 3 : 5) | 48);
        yoa yoaVar2 = this.n;
        boolean z = nd6.a0;
        addView(yoaVar2, dve.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(lk8 lk8Var) {
        return false;
    }

    public vh2 getCheckBox() {
        return this.r;
    }

    @Override // yhb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // yhb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // yhb
    public Editable getEditText() {
        return this.d.getText();
    }

    public h02 getEmojiButton() {
        return this.E;
    }

    @Override // yhb
    public CharSequence getFieldText() {
        pz pzVar = this.d;
        if (pzVar.length() > 0) {
            return pzVar.getText();
        }
        return null;
    }

    @Override // yhb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public yoa getTextView2() {
        return this.n;
    }

    public void i(lk8 lk8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        vh2 vh2Var = this.r;
        if (z == (vh2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        vh2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            vh2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(vh2Var, (Property<vh2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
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
        vh2 vh2Var = this.r;
        if (vh2Var != null) {
            n(p(), false);
            vh2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float L;
        int i;
        if (this.w && f()) {
            boolean z = nd6.a0;
            ImageView imageView = this.h;
            if (z) {
                L = 0.0f;
            } else {
                L = hm.L(imageView != null ? 58.0f : 20.0f);
            }
            float f = L;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                i = hm.L(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, brb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        h02 h02Var;
        ImageView imageView;
        pz pzVar;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            h02Var = this.E;
            imageView = this.f;
            pzVar = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != pzVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30));
                } else if (childAt == h02Var) {
                    h02Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30));
                    } else {
                        yoa yoaVar = this.n;
                        if (childAt == yoaVar) {
                            yoaVar.measure(View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(24.0f), TLObject.FLAG_30));
                        } else {
                            vh2 vh2Var = this.r;
                            if (childAt == vh2Var) {
                                vh2Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30));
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
        pzVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - hm.L(this.F != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : h02Var != null ? op7.Z1 : op7.F1), TLObject.FLAG_30), 0);
        int measuredHeight = pzVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(hm.L(50.0f), pzVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        yoa yoaVar2 = this.n;
        if (yoaVar2 == null || this.y) {
            return;
        }
        yoaVar2.setAlpha(measuredHeight >= hm.L(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // yhb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        wqb wqbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            asb.s(imageView, i, wqbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            asb.s(imageView2, i, wqbVar, PorterDuff.Mode.MULTIPLY);
        }
        h02 h02Var = this.E;
        if (h02Var != null) {
            asb.s(h02Var, i, wqbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        yoa yoaVar = this.n;
        if (yoaVar == null) {
            return;
        }
        yoaVar.l(str, false);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(lk8 lk8Var) {
    }

    public void l(pz pzVar) {
    }

    @Override // v94
    public final void X(float f, int i) {
    }

    public void h(pz pzVar, ActionMode actionMode) {
    }
}
