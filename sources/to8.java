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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class to8 extends FrameLayout implements pmb, wa4 {
    public final o02 E;
    public Integer F;
    public final in0 a;
    public final in0 b;
    public final nvb c;
    public final uz d;
    public sn8 e;
    public final ImageView f;
    public final ImageView h;
    public tta n;
    public final ii2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public to8(Context context, int i, View.OnClickListener onClickListener, nvb nvbVar) {
        super(context);
        float f;
        int i2;
        n63 n63Var = n63.h;
        this.a = new in0(0, this, n63Var, 380L, false);
        this.b = new in0(1, this, n63Var, 380L, false);
        this.c = nvbVar;
        uz uzVar = new uz(this, context, nvbVar, (byte) 2);
        this.d = uzVar;
        final byte b = 1;
        uzVar.setAllowTextEntitiesIntersection(true);
        qwb.X(uzVar, svb.G6, nvbVar);
        qwb.G(uzVar, svb.Xc, nvbVar);
        qwb.D(uzVar, svb.H6, nvbVar);
        uzVar.setTextSize(1, 16.0f);
        uzVar.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        uzVar.setBackground(null);
        uzVar.setImeOptions(uzVar.getImeOptions() | TLObject.FLAG_28);
        uzVar.setInputType(uzVar.getInputType() | TLObject.FLAG_14);
        uzVar.setPadding(ul.M(4.0f), ul.M(10.0f), ul.M(4.0f), ul.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = fg6.a0;
            addView(uzVar, n0f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = svb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qwb.s(imageView, i4, nvbVar, mode);
            addView(imageView, n0f.d(48, 48.0f, (fg6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = svb.Ki;
            kg0 f0 = svb.f0(svb.w0(i5, nvbVar), 1, -1);
            mwb M = qwb.M(i5);
            imageView2.setBackground(f0);
            qwb.j(imageView2, f0, null, M, nvbVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            qwb.s(imageView2, i4, nvbVar, mode);
            imageView2.setContentDescription(fg6.M0(2131751556, null));
            boolean z2 = fg6.a0;
            addView(imageView2, n0f.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            tta ttaVar = new tta(context);
            this.n = ttaVar;
            ttaVar.setTextSize(13);
            this.n.setGravity((fg6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = fg6.a0;
            addView(view, n0f.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            ii2 ii2Var = new ii2(21, nvbVar, context);
            this.r = ii2Var;
            ii2Var.b(-1, i4, svb.k7);
            ii2Var.setContentDescription(fg6.M0(2131754791, null));
            ii2Var.setDrawUnchecked(true);
            ii2Var.a(true, false);
            ii2Var.setAlpha(0.0f);
            ii2Var.setDrawBackgroundAsArc(8);
            addView(ii2Var, n0f.d(48, 48.0f, (fg6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ii2Var.setOnClickListener(new View.OnClickListener(this) { // from class: so8
                public final /* synthetic */ to8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    to8 to8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (to8Var.r.getTag() != null) {
                                to8Var.i(to8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            to8Var.k(to8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = fg6.a0;
            addView(uzVar, n0f.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            o02 o02Var = new o02(context);
            this.E = o02Var;
            qwb.s(o02Var, svb.m6, nvbVar, PorterDuff.Mode.SRC_IN);
            o02Var.j(m02.e, false);
            int M2 = ul.M(9.5f);
            o02Var.setPadding(M2, M2, M2, M2);
            o02Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = fg6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(o02Var, n0f.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = svb.Ki;
            kg0 f02 = svb.f0(svb.w0(i8, nvbVar), 1, -1);
            mwb M3 = qwb.M(i8);
            o02Var.setBackground(f02);
            qwb.j(o02Var, f02, null, M3, nvbVar);
            o02Var.setOnClickListener(new View.OnClickListener(this) { // from class: so8
                public final /* synthetic */ to8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    to8 to8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (to8Var.r.getTag() != null) {
                                to8Var.i(to8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            to8Var.k(to8Var);
                            break;
                    }
                }
            });
            o02Var.setContentDescription(fg6.M0(2131751154, null));
        }
    }

    @Override // pmb
    public final boolean a() {
        return false;
    }

    public final sn8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        sn8 sn8Var = new sn8(getContext(), 38);
        this.e = sn8Var;
        sn8Var.setFocusable(false);
        sn8 sn8Var2 = this.e;
        int i = svb.Ki;
        nvb nvbVar = this.c;
        qwb.R(sn8Var2, svb.f0(svb.w0(i, nvbVar), 1, -1), null, qwb.M(i), nvbVar);
        b7f.a(this.e);
        sn8 sn8Var3 = this.e;
        boolean z = fg6.a0;
        addView(sn8Var3, n0f.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        o02 o02Var = this.E;
        if (o02Var != null) {
            boolean z2 = fg6.a0;
            o02Var.setLayoutParams(n0f.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        uz uzVar = this.d;
        if (uzVar != null) {
            float f = (fg6.a0 ? ((ViewGroup.MarginLayoutParams) uzVar.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) uzVar.getLayoutParams()).leftMargin) / ul.p;
            int i2 = (o02Var != null ? 70 : 19) + 24;
            boolean z3 = fg6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            uzVar.setLayoutParams(n0f.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    @Override // pmb
    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        tta ttaVar = new tta(getContext());
        this.n = ttaVar;
        ttaVar.setTextSize(13);
        this.n.setGravity((fg6.a0 ? 3 : 5) | 48);
        tta ttaVar2 = this.n;
        boolean z = fg6.a0;
        addView(ttaVar2, n0f.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(to8 to8Var) {
        return false;
    }

    public ii2 getCheckBox() {
        return this.r;
    }

    @Override // pmb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // pmb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // pmb
    public Editable getEditText() {
        return this.d.getText();
    }

    public o02 getEmojiButton() {
        return this.E;
    }

    @Override // pmb
    public CharSequence getFieldText() {
        uz uzVar = this.d;
        if (uzVar.length() > 0) {
            return uzVar.getText();
        }
        return null;
    }

    @Override // pmb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public tta getTextView2() {
        return this.n;
    }

    public void i(to8 to8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        ii2 ii2Var = this.r;
        if (z == (ii2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        ii2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            ii2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(ii2Var, (Property<ii2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        uz uzVar = this.d;
        uzVar.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            uzVar.setSelection(uzVar.length());
        }
        uzVar.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ii2 ii2Var = this.r;
        if (ii2Var != null) {
            n(p(), false);
            ii2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = fg6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = ul.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                i = ul.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, svb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        o02 o02Var;
        ImageView imageView;
        uz uzVar;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            o02Var = this.E;
            imageView = this.f;
            uzVar = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != uzVar) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == o02Var) {
                    o02Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30));
                    } else {
                        tta ttaVar = this.n;
                        if (childAt == ttaVar) {
                            ttaVar.measure(View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(24.0f), TLObject.FLAG_30));
                        } else {
                            ii2 ii2Var = this.r;
                            if (childAt == ii2Var) {
                                ii2Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30));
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
        uzVar.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - ul.M(this.F != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : o02Var != null ? yt7.Z1 : yt7.G1), TLObject.FLAG_30), 0);
        int measuredHeight = uzVar.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(ul.M(50.0f), uzVar.getMeasuredHeight()) + (this.w ? 1 : 0));
        tta ttaVar2 = this.n;
        if (ttaVar2 == null || this.y) {
            return;
        }
        ttaVar2.setAlpha(measuredHeight >= ul.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        o02 o02Var;
        if (i == 0) {
            ii2 ii2Var = this.r;
            if (ii2Var != null) {
                CheckBoxBase checkBoxBase = ii2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                ii2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (o02Var = this.E) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        o02Var.setScaleX(f5);
        o02Var.setScaleY(f5);
        o02Var.setAlpha(f4);
        o02Var.setVisibility(f4 > 0.0f ? 0 : 8);
        tta ttaVar = this.n;
        if (ttaVar != null && this.f == null && ttaVar.getVisibility() == 0) {
            sn8 sn8Var = this.e;
            tta ttaVar2 = this.n;
            if (sn8Var != null) {
                ttaVar2.setTranslationY(ul.M(36.0f));
            } else {
                ttaVar2.setTranslationY(ul.M(26.0f) * f4);
            }
        }
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // pmb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        nvb nvbVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            qwb.s(imageView, i, nvbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            qwb.s(imageView2, i, nvbVar, PorterDuff.Mode.MULTIPLY);
        }
        o02 o02Var = this.E;
        if (o02Var != null) {
            qwb.s(o02Var, i, nvbVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        tta ttaVar = this.n;
        if (ttaVar == null) {
            return;
        }
        ttaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(to8 to8Var) {
    }

    public void l(uz uzVar) {
    }

    @Override // wa4
    public final void J(float f, int i) {
    }

    public void h(uz uzVar, ActionMode actionMode) {
    }
}
