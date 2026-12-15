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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class tq8 extends FrameLayout implements zob, pb4 {
    public final p02 E;
    public Integer F;
    public final on0 a;
    public final on0 b;
    public final yxb c;
    public final a00 d;
    public sp8 e;
    public final ImageView f;
    public final ImageView h;
    public vva n;
    public final yi2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public tq8(Context context, int i, View.OnClickListener onClickListener, yxb yxbVar) {
        super(context);
        float f;
        int i2;
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 380L, false);
        this.b = new on0(1, this, f73Var, 380L, false);
        this.c = yxbVar;
        a00 a00Var = new a00(this, context, yxbVar, (byte) 2);
        this.d = a00Var;
        final byte b = 1;
        a00Var.setAllowTextEntitiesIntersection(true);
        ezb.X(a00Var, cyb.A6, yxbVar);
        ezb.G(a00Var, cyb.Rc, yxbVar);
        ezb.D(a00Var, cyb.B6, yxbVar);
        a00Var.setTextSize(1, 16.0f);
        a00Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        a00Var.setBackground(null);
        a00Var.setImeOptions(a00Var.getImeOptions() | TLObject.FLAG_28);
        a00Var.setInputType(a00Var.getInputType() | TLObject.FLAG_14);
        a00Var.setPadding(bm.M(4.0f), bm.M(10.0f), bm.M(4.0f), bm.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = hi6.a0;
            addView(a00Var, h3f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = cyb.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ezb.s(imageView, i4, yxbVar, mode);
            addView(imageView, h3f.d(48, 48.0f, (hi6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = cyb.Ei;
            wv9 c0 = cyb.c0(cyb.u0(i5, yxbVar), 1, -1);
            azb M = ezb.M(i5);
            imageView2.setBackground(c0);
            ezb.j(imageView2, c0, null, M, yxbVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            ezb.s(imageView2, i4, yxbVar, mode);
            imageView2.setContentDescription(hi6.M0(2131751557, null));
            boolean z2 = hi6.a0;
            addView(imageView2, h3f.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            vva vvaVar = new vva(context);
            this.n = vvaVar;
            vvaVar.setTextSize(13);
            this.n.setGravity((hi6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = hi6.a0;
            addView(view, h3f.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            yi2 yi2Var = new yi2(21, yxbVar, context);
            this.r = yi2Var;
            yi2Var.b(-1, i4, cyb.e7);
            yi2Var.setContentDescription(hi6.M0(2131754791, null));
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(true, false);
            yi2Var.setAlpha(0.0f);
            yi2Var.setDrawBackgroundAsArc(8);
            addView(yi2Var, h3f.d(48, 48.0f, (hi6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            yi2Var.setOnClickListener(new View.OnClickListener(this) { // from class: sq8
                public final /* synthetic */ tq8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    tq8 tq8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (tq8Var.r.getTag() != null) {
                                tq8Var.i(tq8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            tq8Var.k(tq8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = hi6.a0;
            addView(a00Var, h3f.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            p02 p02Var = new p02(context);
            this.E = p02Var;
            ezb.s(p02Var, cyb.g6, yxbVar, PorterDuff.Mode.SRC_IN);
            p02Var.j(n02.e, false);
            int M2 = bm.M(9.5f);
            p02Var.setPadding(M2, M2, M2, M2);
            p02Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = hi6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(p02Var, h3f.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = cyb.Ei;
            wv9 c02 = cyb.c0(cyb.u0(i8, yxbVar), 1, -1);
            azb M3 = ezb.M(i8);
            p02Var.setBackground(c02);
            ezb.j(p02Var, c02, null, M3, yxbVar);
            p02Var.setOnClickListener(new View.OnClickListener(this) { // from class: sq8
                public final /* synthetic */ tq8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    tq8 tq8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (tq8Var.r.getTag() != null) {
                                tq8Var.i(tq8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            tq8Var.k(tq8Var);
                            break;
                    }
                }
            });
            p02Var.setContentDescription(hi6.M0(2131751155, null));
        }
    }

    @Override // zob
    public final boolean a() {
        return false;
    }

    public final sp8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        sp8 sp8Var = new sp8(getContext(), 38);
        this.e = sp8Var;
        sp8Var.setFocusable(false);
        sp8 sp8Var2 = this.e;
        int i = cyb.Ei;
        yxb yxbVar = this.c;
        ezb.R(sp8Var2, cyb.c0(cyb.u0(i, yxbVar), 1, -1), null, ezb.M(i), yxbVar);
        r9f.a(this.e);
        sp8 sp8Var3 = this.e;
        boolean z = hi6.a0;
        addView(sp8Var3, h3f.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        p02 p02Var = this.E;
        if (p02Var != null) {
            boolean z2 = hi6.a0;
            p02Var.setLayoutParams(h3f.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        a00 a00Var = this.d;
        if (a00Var != null) {
            float f = (hi6.a0 ? ((ViewGroup.MarginLayoutParams) a00Var.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) a00Var.getLayoutParams()).leftMargin) / bm.p;
            int i2 = (p02Var != null ? 70 : 19) + 24;
            boolean z3 = hi6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            a00Var.setLayoutParams(h3f.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    @Override // zob
    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        vva vvaVar = new vva(getContext());
        this.n = vvaVar;
        vvaVar.setTextSize(13);
        this.n.setGravity((hi6.a0 ? 3 : 5) | 48);
        vva vvaVar2 = this.n;
        boolean z = hi6.a0;
        addView(vvaVar2, h3f.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(tq8 tq8Var) {
        return false;
    }

    public yi2 getCheckBox() {
        return this.r;
    }

    @Override // zob
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // zob
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // zob
    public Editable getEditText() {
        return this.d.getText();
    }

    public p02 getEmojiButton() {
        return this.E;
    }

    @Override // zob
    public CharSequence getFieldText() {
        a00 a00Var = this.d;
        if (a00Var.length() > 0) {
            return a00Var.getText();
        }
        return null;
    }

    @Override // zob
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public vva getTextView2() {
        return this.n;
    }

    public void i(tq8 tq8Var, boolean z) {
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
        a00 a00Var = this.d;
        a00Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            a00Var.setSelection(a00Var.length());
        }
        a00Var.setHint(str);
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
            boolean z = hi6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = bm.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (hi6.a0) {
                i = bm.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, cyb.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        p02 p02Var;
        ImageView imageView;
        a00 a00Var;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            p02Var = this.E;
            imageView = this.f;
            a00Var = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != a00Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == p02Var) {
                    p02Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                    } else {
                        vva vvaVar = this.n;
                        if (childAt == vvaVar) {
                            vvaVar.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30));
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
        a00Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - bm.M(this.F != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : p02Var != null ? rv7.Z1 : rv7.G1), TLObject.FLAG_30), 0);
        int measuredHeight = a00Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(bm.M(50.0f), a00Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        vva vvaVar2 = this.n;
        if (vvaVar2 == null || this.y) {
            return;
        }
        vvaVar2.setAlpha(measuredHeight >= bm.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // zob
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        yxb yxbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            ezb.s(imageView, i, yxbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            ezb.s(imageView2, i, yxbVar, PorterDuff.Mode.MULTIPLY);
        }
        p02 p02Var = this.E;
        if (p02Var != null) {
            ezb.s(p02Var, i, yxbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        vva vvaVar = this.n;
        if (vvaVar == null) {
            return;
        }
        vvaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        p02 p02Var;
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
        if (i != 1 || (p02Var = this.E) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        p02Var.setScaleX(f5);
        p02Var.setScaleY(f5);
        p02Var.setAlpha(f4);
        p02Var.setVisibility(f4 > 0.0f ? 0 : 8);
        vva vvaVar = this.n;
        if (vvaVar != null && this.f == null && vvaVar.getVisibility() == 0) {
            sp8 sp8Var = this.e;
            vva vvaVar2 = this.n;
            if (sp8Var != null) {
                vvaVar2.setTranslationY(bm.M(36.0f));
            } else {
                vvaVar2.setTranslationY(bm.M(26.0f) * f4);
            }
        }
    }

    public void j(boolean z) {
    }

    public void k(tq8 tq8Var) {
    }

    public void l(a00 a00Var) {
    }

    @Override // pb4
    public final void E(float f, int i) {
    }

    public void h(a00 a00Var, ActionMode actionMode) {
    }
}
