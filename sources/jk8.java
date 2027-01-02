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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class jk8 extends FrameLayout implements rcb, s84 {
    public final wy1 H;
    public Integer I;
    public final wn0 a;
    public final wn0 b;
    public final ave c;
    public final k00 d;
    public oj8 e;
    public final ImageView f;
    public final ImageView h;
    public nka n;
    public final cg2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public jk8(Context context, int i, View.OnClickListener onClickListener, ave aveVar) {
        super(context);
        float f;
        int i2;
        q33 q33Var = q33.h;
        this.a = new wn0(0, this, q33Var, 380L, false);
        this.b = new wn0(1, this, q33Var, 380L, false);
        this.c = aveVar;
        k00 k00Var = new k00(this, context, aveVar, (byte) 2);
        this.d = k00Var;
        final byte b = 1;
        k00Var.setAllowTextEntitiesIntersection(true);
        fwe.X(k00Var, eve.A6, aveVar);
        fwe.G(k00Var, eve.Rc, aveVar);
        fwe.D(k00Var, eve.B6, aveVar);
        k00Var.setTextSize(1, 16.0f);
        k00Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        k00Var.setBackground(null);
        k00Var.setImeOptions(k00Var.getImeOptions() | TLObject.FLAG_28);
        k00Var.setInputType(k00Var.getInputType() | TLObject.FLAG_14);
        k00Var.setPadding(pm.M(4.0f), pm.M(10.0f), pm.M(4.0f), pm.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = md6.a0;
            addView(k00Var, f2i.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = eve.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            fwe.s(imageView, i4, aveVar, mode);
            addView(imageView, f2i.d(48, 48.0f, (md6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = eve.Ei;
            km9 d0 = eve.d0(eve.u0(i5, aveVar), 1, -1);
            bwe M = fwe.M(i5);
            imageView2.setBackground(d0);
            fwe.j(imageView2, d0, null, M, aveVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            fwe.s(imageView2, i4, aveVar, mode);
            imageView2.setContentDescription(md6.M0(2131751521, null));
            boolean z2 = md6.a0;
            addView(imageView2, f2i.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            nka nkaVar = new nka(context);
            this.n = nkaVar;
            nkaVar.setTextSize(13);
            this.n.setGravity((md6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = md6.a0;
            addView(view, f2i.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            cg2 cg2Var = new cg2(21, aveVar, context);
            this.r = cg2Var;
            cg2Var.b(-1, i4, eve.e7);
            cg2Var.setContentDescription(md6.M0(2131754791, null));
            cg2Var.setDrawUnchecked(true);
            cg2Var.a(true, false);
            cg2Var.setAlpha(0.0f);
            cg2Var.setDrawBackgroundAsArc(8);
            addView(cg2Var, f2i.d(48, 48.0f, (md6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            cg2Var.setOnClickListener(new View.OnClickListener(this) { // from class: ik8
                public final /* synthetic */ jk8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    jk8 jk8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (jk8Var.r.getTag() != null) {
                                jk8Var.i(jk8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            jk8Var.k(jk8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = md6.a0;
            addView(k00Var, f2i.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            wy1 wy1Var = new wy1(context);
            this.H = wy1Var;
            fwe.s(wy1Var, eve.g6, aveVar, PorterDuff.Mode.SRC_IN);
            wy1Var.j(uy1.e, false);
            int M2 = pm.M(9.5f);
            wy1Var.setPadding(M2, M2, M2, M2);
            wy1Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = md6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(wy1Var, f2i.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = eve.Ei;
            km9 d02 = eve.d0(eve.u0(i8, aveVar), 1, -1);
            bwe M3 = fwe.M(i8);
            wy1Var.setBackground(d02);
            fwe.j(wy1Var, d02, null, M3, aveVar);
            wy1Var.setOnClickListener(new View.OnClickListener(this) { // from class: ik8
                public final /* synthetic */ jk8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    jk8 jk8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (jk8Var.r.getTag() != null) {
                                jk8Var.i(jk8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            jk8Var.k(jk8Var);
                            break;
                    }
                }
            });
            wy1Var.setContentDescription(md6.M0(2131751119, null));
        }
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        wy1 wy1Var;
        if (i == 0) {
            cg2 cg2Var = this.r;
            if (cg2Var != null) {
                CheckBoxBase checkBoxBase = cg2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                cg2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (wy1Var = this.H) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        wy1Var.setScaleX(f5);
        wy1Var.setScaleY(f5);
        wy1Var.setAlpha(f4);
        wy1Var.setVisibility(f4 > 0.0f ? 0 : 8);
        nka nkaVar = this.n;
        if (nkaVar != null && this.f == null && nkaVar.getVisibility() == 0) {
            oj8 oj8Var = this.e;
            nka nkaVar2 = this.n;
            if (oj8Var != null) {
                nkaVar2.setTranslationY(pm.M(36.0f));
            } else {
                nkaVar2.setTranslationY(pm.M(26.0f) * f4);
            }
        }
    }

    @Override // rcb
    public final boolean a() {
        return false;
    }

    public final oj8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        oj8 oj8Var = new oj8(getContext(), 38);
        this.e = oj8Var;
        oj8Var.setFocusable(false);
        oj8 oj8Var2 = this.e;
        int i = eve.Ei;
        ave aveVar = this.c;
        fwe.R(oj8Var2, eve.d0(eve.u0(i, aveVar), 1, -1), null, fwe.M(i), aveVar);
        bai.a(this.e);
        oj8 oj8Var3 = this.e;
        boolean z = md6.a0;
        addView(oj8Var3, f2i.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        wy1 wy1Var = this.H;
        if (wy1Var != null) {
            boolean z2 = md6.a0;
            wy1Var.setLayoutParams(f2i.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        k00 k00Var = this.d;
        if (k00Var != null) {
            float f = (md6.a0 ? ((ViewGroup.MarginLayoutParams) k00Var.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) k00Var.getLayoutParams()).leftMargin) / pm.p;
            int i2 = (wy1Var != null ? 70 : 19) + 24;
            boolean z3 = md6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            k00Var.setLayoutParams(f2i.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    @Override // rcb
    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        nka nkaVar = new nka(getContext());
        this.n = nkaVar;
        nkaVar.setTextSize(13);
        this.n.setGravity((md6.a0 ? 3 : 5) | 48);
        nka nkaVar2 = this.n;
        boolean z = md6.a0;
        addView(nkaVar2, f2i.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(jk8 jk8Var) {
        return false;
    }

    public cg2 getCheckBox() {
        return this.r;
    }

    @Override // rcb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // rcb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // rcb
    public Editable getEditText() {
        return this.d.getText();
    }

    public wy1 getEmojiButton() {
        return this.H;
    }

    @Override // rcb
    public CharSequence getFieldText() {
        k00 k00Var = this.d;
        if (k00Var.length() > 0) {
            return k00Var.getText();
        }
        return null;
    }

    @Override // rcb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public nka getTextView2() {
        return this.n;
    }

    public void i(jk8 jk8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        cg2 cg2Var = this.r;
        if (z == (cg2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        cg2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            cg2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(cg2Var, (Property<cg2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        k00 k00Var = this.d;
        k00Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            k00Var.setSelection(k00Var.length());
        }
        k00Var.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cg2 cg2Var = this.r;
        if (cg2Var != null) {
            n(p(), false);
            cg2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = md6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = pm.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (md6.a0) {
                i = pm.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, eve.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        wy1 wy1Var;
        ImageView imageView;
        k00 k00Var;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            wy1Var = this.H;
            imageView = this.f;
            k00Var = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != k00Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == wy1Var) {
                    wy1Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
                    } else {
                        nka nkaVar = this.n;
                        if (childAt == nkaVar) {
                            nkaVar.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30));
                        } else {
                            cg2 cg2Var = this.r;
                            if (childAt == cg2Var) {
                                cg2Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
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
        k00Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - pm.M(this.I != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : wy1Var != null ? jq7.Z1 : jq7.G1), TLObject.FLAG_30), 0);
        int measuredHeight = k00Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(pm.M(50.0f), k00Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        nka nkaVar2 = this.n;
        if (nkaVar2 == null || this.y) {
            return;
        }
        nkaVar2.setAlpha(measuredHeight >= pm.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // rcb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        ave aveVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            fwe.s(imageView, i, aveVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            fwe.s(imageView2, i, aveVar, PorterDuff.Mode.MULTIPLY);
        }
        wy1 wy1Var = this.H;
        if (wy1Var != null) {
            fwe.s(wy1Var, i, aveVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        nka nkaVar = this.n;
        if (nkaVar == null) {
            return;
        }
        nkaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.I = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(jk8 jk8Var) {
    }

    public void l(k00 k00Var) {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }

    public void h(k00 k00Var, ActionMode actionMode) {
    }
}
