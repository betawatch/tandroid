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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class ay8 extends FrameLayout implements ayb, fg4 {
    public final m22 H;
    public Integer I;
    public final ep0 a;
    public final ep0 b;
    public final z6c c;
    public final g10 d;
    public zw8 e;
    public final ImageView f;
    public final ImageView h;
    public q4b n;
    public final dl2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public ay8(Context context, int i, View.OnClickListener onClickListener, z6c z6cVar) {
        super(context);
        float f;
        int i2;
        k93 k93Var = k93.h;
        this.a = new ep0(0, this, k93Var, 380L, false);
        this.b = new ep0(1, this, k93Var, 380L, false);
        this.c = z6cVar;
        g10 g10Var = new g10(this, context, z6cVar, (byte) 2);
        this.d = g10Var;
        final byte b = 1;
        g10Var.setAllowTextEntitiesIntersection(true);
        f8c.X(g10Var, d7c.A6, z6cVar);
        f8c.G(g10Var, d7c.Rc, z6cVar);
        f8c.D(g10Var, d7c.B6, z6cVar);
        g10Var.setTextSize(1, 16.0f);
        g10Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        g10Var.setBackground(null);
        g10Var.setImeOptions(g10Var.getImeOptions() | TLObject.FLAG_28);
        g10Var.setInputType(g10Var.getInputType() | TLObject.FLAG_14);
        g10Var.setPadding(cn.M(4.0f), cn.M(10.0f), cn.M(4.0f), cn.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = uo6.a0;
            addView(g10Var, eff.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = d7c.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            f8c.s(imageView, i4, z6cVar, mode);
            addView(imageView, eff.d(48, 48.0f, (uo6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = d7c.Ei;
            k3a d0 = d7c.d0(d7c.u0(i5, z6cVar), 1, -1);
            b8c M = f8c.M(i5);
            imageView2.setBackground(d0);
            f8c.j(imageView2, d0, null, M, z6cVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            f8c.s(imageView2, i4, z6cVar, mode);
            imageView2.setContentDescription(uo6.M0(2131751521, null));
            boolean z2 = uo6.a0;
            addView(imageView2, eff.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            q4b q4bVar = new q4b(context);
            this.n = q4bVar;
            q4bVar.setTextSize(13);
            this.n.setGravity((uo6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = uo6.a0;
            addView(view, eff.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            dl2 dl2Var = new dl2(21, z6cVar, context);
            this.r = dl2Var;
            dl2Var.b(-1, i4, d7c.e7);
            dl2Var.setContentDescription(uo6.M0(2131754791, null));
            dl2Var.setDrawUnchecked(true);
            dl2Var.a(true, false);
            dl2Var.setAlpha(0.0f);
            dl2Var.setDrawBackgroundAsArc(8);
            addView(dl2Var, eff.d(48, 48.0f, (uo6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            dl2Var.setOnClickListener(new View.OnClickListener(this) { // from class: zx8
                public final /* synthetic */ ay8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    ay8 ay8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (ay8Var.r.getTag() != null) {
                                ay8Var.i(ay8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            ay8Var.k(ay8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = uo6.a0;
            addView(g10Var, eff.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            m22 m22Var = new m22(context);
            this.H = m22Var;
            f8c.s(m22Var, d7c.g6, z6cVar, PorterDuff.Mode.SRC_IN);
            m22Var.j(k22.e, false);
            int M2 = cn.M(9.5f);
            m22Var.setPadding(M2, M2, M2, M2);
            m22Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = uo6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(m22Var, eff.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = d7c.Ei;
            k3a d02 = d7c.d0(d7c.u0(i8, z6cVar), 1, -1);
            b8c M3 = f8c.M(i8);
            m22Var.setBackground(d02);
            f8c.j(m22Var, d02, null, M3, z6cVar);
            m22Var.setOnClickListener(new View.OnClickListener(this) { // from class: zx8
                public final /* synthetic */ ay8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    ay8 ay8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (ay8Var.r.getTag() != null) {
                                ay8Var.i(ay8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            ay8Var.k(ay8Var);
                            break;
                    }
                }
            });
            m22Var.setContentDescription(uo6.M0(2131751119, null));
        }
    }

    @Override // ayb
    public final boolean a() {
        return false;
    }

    public final zw8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        zw8 zw8Var = new zw8(getContext(), 38);
        this.e = zw8Var;
        zw8Var.setFocusable(false);
        zw8 zw8Var2 = this.e;
        int i = d7c.Ei;
        z6c z6cVar = this.c;
        f8c.R(zw8Var2, d7c.d0(d7c.u0(i, z6cVar), 1, -1), null, f8c.M(i), z6cVar);
        slf.a(this.e);
        zw8 zw8Var3 = this.e;
        boolean z = uo6.a0;
        addView(zw8Var3, eff.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        m22 m22Var = this.H;
        if (m22Var != null) {
            boolean z2 = uo6.a0;
            m22Var.setLayoutParams(eff.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        g10 g10Var = this.d;
        if (g10Var != null) {
            float f = (uo6.a0 ? ((ViewGroup.MarginLayoutParams) g10Var.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) g10Var.getLayoutParams()).leftMargin) / cn.p;
            int i2 = (m22Var != null ? 70 : 19) + 24;
            boolean z3 = uo6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            g10Var.setLayoutParams(eff.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    @Override // ayb
    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        q4b q4bVar = new q4b(getContext());
        this.n = q4bVar;
        q4bVar.setTextSize(13);
        this.n.setGravity((uo6.a0 ? 3 : 5) | 48);
        q4b q4bVar2 = this.n;
        boolean z = uo6.a0;
        addView(q4bVar2, eff.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(ay8 ay8Var) {
        return false;
    }

    public dl2 getCheckBox() {
        return this.r;
    }

    @Override // ayb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // ayb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // ayb
    public Editable getEditText() {
        return this.d.getText();
    }

    public m22 getEmojiButton() {
        return this.H;
    }

    @Override // ayb
    public CharSequence getFieldText() {
        g10 g10Var = this.d;
        if (g10Var.length() > 0) {
            return g10Var.getText();
        }
        return null;
    }

    @Override // ayb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public q4b getTextView2() {
        return this.n;
    }

    public void i(ay8 ay8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        dl2 dl2Var = this.r;
        if (z == (dl2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        dl2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            dl2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(dl2Var, (Property<dl2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        g10 g10Var = this.d;
        g10Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            g10Var.setSelection(g10Var.length());
        }
        g10Var.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dl2 dl2Var = this.r;
        if (dl2Var != null) {
            n(p(), false);
            dl2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = uo6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = cn.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (uo6.a0) {
                i = cn.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, d7c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        m22 m22Var;
        ImageView imageView;
        g10 g10Var;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            m22Var = this.H;
            imageView = this.f;
            g10Var = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != g10Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == m22Var) {
                    m22Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
                    } else {
                        q4b q4bVar = this.n;
                        if (childAt == q4bVar) {
                            q4bVar.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), TLObject.FLAG_30));
                        } else {
                            dl2 dl2Var = this.r;
                            if (childAt == dl2Var) {
                                dl2Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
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
        g10Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - cn.M(this.I != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : m22Var != null ? v28.Z1 : v28.G1), TLObject.FLAG_30), 0);
        int measuredHeight = g10Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(cn.M(50.0f), g10Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        q4b q4bVar2 = this.n;
        if (q4bVar2 == null || this.y) {
            return;
        }
        q4bVar2.setAlpha(measuredHeight >= cn.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // ayb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        z6c z6cVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            f8c.s(imageView, i, z6cVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            f8c.s(imageView2, i, z6cVar, PorterDuff.Mode.MULTIPLY);
        }
        m22 m22Var = this.H;
        if (m22Var != null) {
            f8c.s(m22Var, i, z6cVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        q4b q4bVar = this.n;
        if (q4bVar == null) {
            return;
        }
        q4bVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.I = Integer.valueOf(i);
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        m22 m22Var;
        if (i == 0) {
            dl2 dl2Var = this.r;
            if (dl2Var != null) {
                CheckBoxBase checkBoxBase = dl2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                dl2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (m22Var = this.H) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        m22Var.setScaleX(f5);
        m22Var.setScaleY(f5);
        m22Var.setAlpha(f4);
        m22Var.setVisibility(f4 > 0.0f ? 0 : 8);
        q4b q4bVar = this.n;
        if (q4bVar != null && this.f == null && q4bVar.getVisibility() == 0) {
            zw8 zw8Var = this.e;
            q4b q4bVar2 = this.n;
            if (zw8Var != null) {
                q4bVar2.setTranslationY(cn.M(36.0f));
            } else {
                q4bVar2.setTranslationY(cn.M(26.0f) * f4);
            }
        }
    }

    public void j(boolean z) {
    }

    public void k(ay8 ay8Var) {
    }

    public void l(g10 g10Var) {
    }

    public void h(g10 g10Var, ActionMode actionMode) {
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }
}
