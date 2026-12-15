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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class qq8 extends FrameLayout implements sob, nb4 {
    public final p02 E;
    public Integer F;
    public final on0 a;
    public final on0 b;
    public final rxb c;
    public final a00 d;
    public pp8 e;
    public final ImageView f;
    public final ImageView h;
    public sva n;
    public final yi2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public qq8(Context context, int i, View.OnClickListener onClickListener, rxb rxbVar) {
        super(context);
        float f;
        int i2;
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 380L, false);
        this.b = new on0(1, this, f73Var, 380L, false);
        this.c = rxbVar;
        a00 a00Var = new a00(this, context, rxbVar, (byte) 2);
        this.d = a00Var;
        final byte b = 1;
        a00Var.setAllowTextEntitiesIntersection(true);
        xyb.X(a00Var, vxb.A6, rxbVar);
        xyb.G(a00Var, vxb.Rc, rxbVar);
        xyb.D(a00Var, vxb.B6, rxbVar);
        a00Var.setTextSize(1, 16.0f);
        a00Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        a00Var.setBackground(null);
        a00Var.setImeOptions(a00Var.getImeOptions() | TLObject.FLAG_28);
        a00Var.setInputType(a00Var.getInputType() | TLObject.FLAG_14);
        a00Var.setPadding(bm.M(4.0f), bm.M(10.0f), bm.M(4.0f), bm.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = fi6.a0;
            addView(a00Var, x2f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = vxb.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            xyb.s(imageView, i4, rxbVar, mode);
            addView(imageView, x2f.d(48, 48.0f, (fi6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = vxb.Ei;
            tv9 c0 = vxb.c0(vxb.u0(i5, rxbVar), 1, -1);
            tyb M = xyb.M(i5);
            imageView2.setBackground(c0);
            xyb.j(imageView2, c0, null, M, rxbVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            xyb.s(imageView2, i4, rxbVar, mode);
            imageView2.setContentDescription(fi6.M0(2131751557, null));
            boolean z2 = fi6.a0;
            addView(imageView2, x2f.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            sva svaVar = new sva(context);
            this.n = svaVar;
            svaVar.setTextSize(13);
            this.n.setGravity((fi6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = fi6.a0;
            addView(view, x2f.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            yi2 yi2Var = new yi2(21, rxbVar, context);
            this.r = yi2Var;
            yi2Var.b(-1, i4, vxb.e7);
            yi2Var.setContentDescription(fi6.M0(2131754791, null));
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(true, false);
            yi2Var.setAlpha(0.0f);
            yi2Var.setDrawBackgroundAsArc(8);
            addView(yi2Var, x2f.d(48, 48.0f, (fi6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            yi2Var.setOnClickListener(new View.OnClickListener(this) { // from class: pq8
                public final /* synthetic */ qq8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    qq8 qq8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (qq8Var.r.getTag() != null) {
                                qq8Var.i(qq8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            qq8Var.k(qq8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = fi6.a0;
            addView(a00Var, x2f.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            p02 p02Var = new p02(context);
            this.E = p02Var;
            xyb.s(p02Var, vxb.g6, rxbVar, PorterDuff.Mode.SRC_IN);
            p02Var.j(n02.e, false);
            int M2 = bm.M(9.5f);
            p02Var.setPadding(M2, M2, M2, M2);
            p02Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = fi6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(p02Var, x2f.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = vxb.Ei;
            tv9 c02 = vxb.c0(vxb.u0(i8, rxbVar), 1, -1);
            tyb M3 = xyb.M(i8);
            p02Var.setBackground(c02);
            xyb.j(p02Var, c02, null, M3, rxbVar);
            p02Var.setOnClickListener(new View.OnClickListener(this) { // from class: pq8
                public final /* synthetic */ qq8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    qq8 qq8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (qq8Var.r.getTag() != null) {
                                qq8Var.i(qq8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            qq8Var.k(qq8Var);
                            break;
                    }
                }
            });
            p02Var.setContentDescription(fi6.M0(2131751155, null));
        }
    }

    @Override // sob
    public final boolean a() {
        return false;
    }

    public final pp8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        pp8 pp8Var = new pp8(getContext(), 38);
        this.e = pp8Var;
        pp8Var.setFocusable(false);
        pp8 pp8Var2 = this.e;
        int i = vxb.Ei;
        rxb rxbVar = this.c;
        xyb.R(pp8Var2, vxb.c0(vxb.u0(i, rxbVar), 1, -1), null, xyb.M(i), rxbVar);
        h9f.a(this.e);
        pp8 pp8Var3 = this.e;
        boolean z = fi6.a0;
        addView(pp8Var3, x2f.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        p02 p02Var = this.E;
        if (p02Var != null) {
            boolean z2 = fi6.a0;
            p02Var.setLayoutParams(x2f.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        a00 a00Var = this.d;
        if (a00Var != null) {
            float f = (fi6.a0 ? ((ViewGroup.MarginLayoutParams) a00Var.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) a00Var.getLayoutParams()).leftMargin) / bm.p;
            int i2 = (p02Var != null ? 70 : 19) + 24;
            boolean z3 = fi6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            a00Var.setLayoutParams(x2f.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    @Override // sob
    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        sva svaVar = new sva(getContext());
        this.n = svaVar;
        svaVar.setTextSize(13);
        this.n.setGravity((fi6.a0 ? 3 : 5) | 48);
        sva svaVar2 = this.n;
        boolean z = fi6.a0;
        addView(svaVar2, x2f.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(qq8 qq8Var) {
        return false;
    }

    public yi2 getCheckBox() {
        return this.r;
    }

    @Override // sob
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // sob
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // sob
    public Editable getEditText() {
        return this.d.getText();
    }

    public p02 getEmojiButton() {
        return this.E;
    }

    @Override // sob
    public CharSequence getFieldText() {
        a00 a00Var = this.d;
        if (a00Var.length() > 0) {
            return a00Var.getText();
        }
        return null;
    }

    @Override // sob
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public sva getTextView2() {
        return this.n;
    }

    public void i(qq8 qq8Var, boolean z) {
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
            boolean z = fi6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = bm.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fi6.a0) {
                i = bm.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, vxb.h0);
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
                        sva svaVar = this.n;
                        if (childAt == svaVar) {
                            svaVar.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30));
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
        a00Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - bm.M(this.F != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : p02Var != null ? ov7.Z1 : ov7.G1), TLObject.FLAG_30), 0);
        int measuredHeight = a00Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(bm.M(50.0f), a00Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        sva svaVar2 = this.n;
        if (svaVar2 == null || this.y) {
            return;
        }
        svaVar2.setAlpha(measuredHeight >= bm.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // sob
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        rxb rxbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            xyb.s(imageView, i, rxbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            xyb.s(imageView2, i, rxbVar, PorterDuff.Mode.MULTIPLY);
        }
        p02 p02Var = this.E;
        if (p02Var != null) {
            xyb.s(p02Var, i, rxbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        sva svaVar = this.n;
        if (svaVar == null) {
            return;
        }
        svaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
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
        sva svaVar = this.n;
        if (svaVar != null && this.f == null && svaVar.getVisibility() == 0) {
            pp8 pp8Var = this.e;
            sva svaVar2 = this.n;
            if (pp8Var != null) {
                svaVar2.setTranslationY(bm.M(36.0f));
            } else {
                svaVar2.setTranslationY(bm.M(26.0f) * f4);
            }
        }
    }

    public void j(boolean z) {
    }

    public void k(qq8 qq8Var) {
    }

    public void l(a00 a00Var) {
    }

    @Override // nb4
    public final void F(float f, int i) {
    }

    public void h(a00 a00Var, ActionMode actionMode) {
    }
}
