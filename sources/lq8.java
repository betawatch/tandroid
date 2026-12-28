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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class lq8 extends FrameLayout implements cnb, kc4 {
    public final m02 H;
    public Integer I;
    public final fo0 a;
    public final fo0 b;
    public final wie c;
    public final p00 d;
    public kp8 e;
    public final ImageView f;
    public final ImageView h;
    public hua n;
    public final ji2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public lq8(Context context, int i, View.OnClickListener onClickListener, wie wieVar) {
        super(context);
        float f;
        int i2;
        h63 h63Var = h63.h;
        this.a = new fo0(0, this, h63Var, 380L, false);
        this.b = new fo0(1, this, h63Var, 380L, false);
        this.c = wieVar;
        p00 p00Var = new p00(this, context, wieVar, (byte) 2);
        this.d = p00Var;
        final byte b = 1;
        p00Var.setAllowTextEntitiesIntersection(true);
        cke.X(p00Var, aje.A6, wieVar);
        cke.G(p00Var, aje.Rc, wieVar);
        cke.D(p00Var, aje.B6, wieVar);
        p00Var.setTextSize(1, 16.0f);
        p00Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        p00Var.setBackground(null);
        p00Var.setImeOptions(p00Var.getImeOptions() | TLObject.FLAG_28);
        p00Var.setInputType(p00Var.getInputType() | TLObject.FLAG_14);
        p00Var.setPadding(nm.M(4.0f), nm.M(10.0f), nm.M(4.0f), nm.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = ki6.a0;
            addView(p00Var, nqh.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = aje.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            cke.s(imageView, i4, wieVar, mode);
            addView(imageView, nqh.d(48, 48.0f, (ki6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = aje.Ei;
            wu9 d0 = aje.d0(aje.u0(i5, wieVar), 1, -1);
            yje M = cke.M(i5);
            imageView2.setBackground(d0);
            cke.j(imageView2, d0, null, M, wieVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            cke.s(imageView2, i4, wieVar, mode);
            imageView2.setContentDescription(ki6.M0(2131751521, null));
            boolean z2 = ki6.a0;
            addView(imageView2, nqh.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            hua huaVar = new hua(context);
            this.n = huaVar;
            huaVar.setTextSize(13);
            this.n.setGravity((ki6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = ki6.a0;
            addView(view, nqh.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            ji2 ji2Var = new ji2(21, wieVar, context);
            this.r = ji2Var;
            ji2Var.b(-1, i4, aje.e7);
            ji2Var.setContentDescription(ki6.M0(2131754791, null));
            ji2Var.setDrawUnchecked(true);
            ji2Var.a(true, false);
            ji2Var.setAlpha(0.0f);
            ji2Var.setDrawBackgroundAsArc(8);
            addView(ji2Var, nqh.d(48, 48.0f, (ki6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ji2Var.setOnClickListener(new View.OnClickListener(this) { // from class: kq8
                public final /* synthetic */ lq8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    lq8 lq8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (lq8Var.r.getTag() != null) {
                                lq8Var.i(lq8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            lq8Var.k(lq8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = ki6.a0;
            addView(p00Var, nqh.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            m02 m02Var = new m02(context);
            this.H = m02Var;
            cke.s(m02Var, aje.g6, wieVar, PorterDuff.Mode.SRC_IN);
            m02Var.j(k02.e, false);
            int M2 = nm.M(9.5f);
            m02Var.setPadding(M2, M2, M2, M2);
            m02Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = ki6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(m02Var, nqh.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = aje.Ei;
            wu9 d02 = aje.d0(aje.u0(i8, wieVar), 1, -1);
            yje M3 = cke.M(i8);
            m02Var.setBackground(d02);
            cke.j(m02Var, d02, null, M3, wieVar);
            m02Var.setOnClickListener(new View.OnClickListener(this) { // from class: kq8
                public final /* synthetic */ lq8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    lq8 lq8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (lq8Var.r.getTag() != null) {
                                lq8Var.i(lq8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            lq8Var.k(lq8Var);
                            break;
                    }
                }
            });
            m02Var.setContentDescription(ki6.M0(2131751119, null));
        }
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        m02 m02Var;
        if (i == 0) {
            ji2 ji2Var = this.r;
            if (ji2Var != null) {
                CheckBoxBase checkBoxBase = ji2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                ji2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (m02Var = this.H) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        m02Var.setScaleX(f5);
        m02Var.setScaleY(f5);
        m02Var.setAlpha(f4);
        m02Var.setVisibility(f4 > 0.0f ? 0 : 8);
        hua huaVar = this.n;
        if (huaVar != null && this.f == null && huaVar.getVisibility() == 0) {
            kp8 kp8Var = this.e;
            hua huaVar2 = this.n;
            if (kp8Var != null) {
                huaVar2.setTranslationY(nm.M(36.0f));
            } else {
                huaVar2.setTranslationY(nm.M(26.0f) * f4);
            }
        }
    }

    @Override // cnb
    public final boolean a() {
        return false;
    }

    public final kp8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        kp8 kp8Var = new kp8(getContext(), 38);
        this.e = kp8Var;
        kp8Var.setFocusable(false);
        kp8 kp8Var2 = this.e;
        int i = aje.Ei;
        wie wieVar = this.c;
        cke.R(kp8Var2, aje.d0(aje.u0(i, wieVar), 1, -1), null, cke.M(i), wieVar);
        cxh.a(this.e);
        kp8 kp8Var3 = this.e;
        boolean z = ki6.a0;
        addView(kp8Var3, nqh.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        m02 m02Var = this.H;
        if (m02Var != null) {
            boolean z2 = ki6.a0;
            m02Var.setLayoutParams(nqh.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        p00 p00Var = this.d;
        if (p00Var != null) {
            float f = (ki6.a0 ? ((ViewGroup.MarginLayoutParams) p00Var.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) p00Var.getLayoutParams()).leftMargin) / nm.p;
            int i2 = (m02Var != null ? 70 : 19) + 24;
            boolean z3 = ki6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            p00Var.setLayoutParams(nqh.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    @Override // cnb
    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        hua huaVar = new hua(getContext());
        this.n = huaVar;
        huaVar.setTextSize(13);
        this.n.setGravity((ki6.a0 ? 3 : 5) | 48);
        hua huaVar2 = this.n;
        boolean z = ki6.a0;
        addView(huaVar2, nqh.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(lq8 lq8Var) {
        return false;
    }

    public ji2 getCheckBox() {
        return this.r;
    }

    @Override // cnb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // cnb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // cnb
    public Editable getEditText() {
        return this.d.getText();
    }

    public m02 getEmojiButton() {
        return this.H;
    }

    @Override // cnb
    public CharSequence getFieldText() {
        p00 p00Var = this.d;
        if (p00Var.length() > 0) {
            return p00Var.getText();
        }
        return null;
    }

    @Override // cnb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public hua getTextView2() {
        return this.n;
    }

    public void i(lq8 lq8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        ji2 ji2Var = this.r;
        if (z == (ji2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        ji2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            ji2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(ji2Var, (Property<ji2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        p00 p00Var = this.d;
        p00Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            p00Var.setSelection(p00Var.length());
        }
        p00Var.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ji2 ji2Var = this.r;
        if (ji2Var != null) {
            n(p(), false);
            ji2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = ki6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = nm.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
                i = nm.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, aje.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        m02 m02Var;
        ImageView imageView;
        p00 p00Var;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            m02Var = this.H;
            imageView = this.f;
            p00Var = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != p00Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == m02Var) {
                    m02Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30));
                    } else {
                        hua huaVar = this.n;
                        if (childAt == huaVar) {
                            huaVar.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), TLObject.FLAG_30));
                        } else {
                            ji2 ji2Var = this.r;
                            if (childAt == ji2Var) {
                                ji2Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30));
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
        p00Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - nm.M(this.I != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : m02Var != null ? yv7.Z1 : yv7.G1), TLObject.FLAG_30), 0);
        int measuredHeight = p00Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(nm.M(50.0f), p00Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        hua huaVar2 = this.n;
        if (huaVar2 == null || this.y) {
            return;
        }
        huaVar2.setAlpha(measuredHeight >= nm.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // cnb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        wie wieVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            cke.s(imageView, i, wieVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            cke.s(imageView2, i, wieVar, PorterDuff.Mode.MULTIPLY);
        }
        m02 m02Var = this.H;
        if (m02Var != null) {
            cke.s(m02Var, i, wieVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        hua huaVar = this.n;
        if (huaVar == null) {
            return;
        }
        huaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.I = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(lq8 lq8Var) {
    }

    public void l(p00 p00Var) {
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }

    public void h(p00 p00Var, ActionMode actionMode) {
    }
}
